package Manager;

import Entity.Reservation;
import Entity.Vehicle;
import Repository.ReservationRepository;
import enums.VehicleStatus;
import enums.VehicleType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public class VehicleManager {
    private final ConcurrentHashMap<Integer,Vehicle> vehicleMap;
    private final ConcurrentHashMap<Integer, List<Integer>>  vehicleBookingIds ;

    private final ConcurrentHashMap<Integer, ReentrantLock> vehicleLockMap;

    private ReservationRepository reservationRepository;

    public VehicleManager() {
        vehicleMap=new ConcurrentHashMap<>();
        vehicleBookingIds =new ConcurrentHashMap<>();
        vehicleLockMap=new ConcurrentHashMap<>();
    }

    public void addVehicle(Vehicle vehicle)
    {
        if(!vehicleMap.containsKey(vehicle.getVehicleId()))
            vehicleMap.put(vehicle.getVehicleId(),vehicle);
        else
            System.out.println("vehicle with id "+vehicle.getVehicleId()+"already present in store");
    }

    public Optional<Vehicle> getVehicle(int vehicleId)
    {
        return Optional.ofNullable(vehicleMap.get(vehicleId));
    }

    public ReentrantLock lockForVehicle(int vehicleId)
    {
        vehicleLockMap.putIfAbsent(vehicleId,new ReentrantLock());
        return vehicleLockMap.get(vehicleId);
    }

    public boolean isAvailable(int vehicleId, LocalDate from, LocalDate to)
    {
        Vehicle vehicle1=vehicleMap.get(vehicleId);
        if(vehicle1==null)
            return false;
        if(vehicle1.getVehicleStatus()==VehicleStatus.MAINTAINANCE)
            return false;
        DateInterval requested = new DateInterval(from,to);
        List<Integer> reservationIds=vehicleBookingIds.get(vehicleId);
        if(reservationIds == null || reservationIds.isEmpty()) {
            return true;
        }

        for(int resId:reservationIds)
        {

            Reservation reservation=reservationRepository.findById(resId).get();
            LocalDate bookedFrom = reservation.getFrom();
            LocalDate bookedTill = reservation.getTo();
            DateInterval bookedInterval = new DateInterval(bookedFrom, bookedTill);
            boolean res=bookedInterval.checkForOverlappingInterval(requested);
            if(res)
               return false;

        }

        return true;
    }

    public boolean reserve(int vehicleId,int resId,LocalDate from,LocalDate to)
    {
        ReentrantLock reentrantLock=lockForVehicle(vehicleId);
        reentrantLock.lock();
        try{
            if(!isAvailable(vehicleId,from,to))
                return false;
            vehicleBookingIds.putIfAbsent(vehicleId,new ArrayList<>());
            vehicleBookingIds.get(vehicleId).add(resId);

            vehicleMap.get(vehicleId).setVehicleStatus(VehicleStatus.BOOKED);
            return true;
        }finally{
            reentrantLock.unlock();
        }
    }

    public void releaseVehicle(int vehicleId,int reservationId)
    {
        ReentrantLock lock = lockForVehicle(vehicleId);
        lock.lock();

        try
        {

            List<Integer> ids = vehicleBookingIds.get(vehicleId);
            if(ids!=null)
                ids.remove(Integer.valueOf(reservationId));

            List<Integer> stillBooked = vehicleBookingIds.get(vehicleId);
            if (stillBooked == null || stillBooked.isEmpty()) {
                vehicleMap.get(vehicleId).setVehicleStatus(VehicleStatus.AVAILABLE);
            }

        }finally{
            lock.unlock();
        }

    }

    public List<Vehicle> getAvailableVehicles(VehicleType vehicleType,LocalDate from,LocalDate to)
    {
        return vehicleMap.values().stream().filter(v->v.getVehicleType()==vehicleType).filter(v->isAvailable(v.getVehicleId(),from,to)).collect(Collectors.toList());
    }

    public void setReservationRepository(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }
}
