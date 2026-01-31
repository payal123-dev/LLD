package ElevatorManager;

import Entity.ElevatorCar;
import enums.ElevatorDirection;

import java.util.concurrent.PriorityBlockingQueue;


public class ElevatorController implements Runnable{
    ElevatorCar elevatorCar;
    PriorityBlockingQueue<Integer> upMinPQ;
    PriorityBlockingQueue<Integer> downMaxPQ;

    private final Object monitor=new Object();

    public ElevatorController(ElevatorCar elevatorCar) {
        this.elevatorCar = elevatorCar;
        upMinPQ=new PriorityBlockingQueue<>();
        downMaxPQ=new PriorityBlockingQueue<>(10,(a,b) -> b - a);
    }

    public void submitRequest(int destinationFloor)
    {
        enqueueRequest(destinationFloor);
    }

    private void enqueueRequest(int destinationFloor)
    {
        System.out.println("Request details-> destinationFloor: " +
                destinationFloor + " accepted by elevator:" + elevatorCar.getElevatorId());
        if (destinationFloor == elevatorCar.getNextFloorStoppage()){
                return;
            }

        if(destinationFloor>=elevatorCar.getNextFloorStoppage())
        {
            if(!upMinPQ.contains(destinationFloor))
                    upMinPQ.offer(destinationFloor);
        }
        else {
            if(!downMaxPQ.contains(destinationFloor))
                downMaxPQ.offer(destinationFloor);
        }

        synchronized(monitor)
        {
            monitor.notify();
        }
    }
    @Override
    public void run() {
        controlElevator();
    }

    public void controlElevator() {
        while(true)
        {
            synchronized(monitor)
            {
                while(upMinPQ.isEmpty() && downMaxPQ.isEmpty())
                {
                    try
                    {
                        System.out.println("elevator :"+elevatorCar.getElevatorId()+" isIDLE");
                        elevatorCar.setElevatorDirection(ElevatorDirection.IDLE);
                        monitor.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }

            while(!upMinPQ.isEmpty())
            {
                int floor=upMinPQ.poll();
                System.out.println("Serving floor"+ floor +"by elvevator: "+elevatorCar.getElevatorId()+"current floor: "+elevatorCar.getCurrentFloor());
                elevatorCar.moveElevator(floor);
            }

            while(!downMaxPQ.isEmpty())
            {
                int floor=downMaxPQ.poll();
                System.out.println("Serving floor"+ floor +"by elvevator: "+elevatorCar.getElevatorId()+"current floor: "+elevatorCar.getCurrentFloor());
                elevatorCar.moveElevator(floor);
            }
        }
    }

    public ElevatorCar getElevatorCar() {
        return elevatorCar;
    }

    public PriorityBlockingQueue<Integer> getUpMinPQ() {
        return upMinPQ;
    }

    public PriorityBlockingQueue<Integer> getDownMaxPQ() {
        return downMaxPQ;
    }

    public Object getMonitor() {
        return monitor;
    }
}
