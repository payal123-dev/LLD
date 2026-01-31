package Order;

import Entity.Address;

import java.util.List;

public class User {

    public int userId;
   public  String userName;
    public Address address;

    Cart cartDetails;
    List<Integer> orderIdsList;

    public User(int userId, String userName, Address address) {
        this.userId = userId;
        this.userName = userName;
        this.address = address;
        this.cartDetails=new Cart();
    }

    //get UserCart
    public Cart getUserCart(){
        return cartDetails;
    }

}
