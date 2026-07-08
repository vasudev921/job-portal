import java.util.*;
public class Customer {
    public void bookCourier(ArrayList<Deliverydetails>deliveries,Scanner sc){
        System.out.println("Enter Customer Name:");
        String name=sc.next();
        System.out.println("Enter phone Name:");
        long phone=sc.nextLong();
        System.out.println("Enter Courier Id:");
        int id=sc.nextInt();
        deliveries.add(new Deliverydetails(name,phone,id,"In Transit"));
        System.out.println("Courier Booked Successfully");

        

    }
    
}