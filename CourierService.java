import  java.util.*;
public class CourierService {
    public void addCourier(ArrayList<Courier>courier,Scanner sc){
        System.out.println("Enter Courier Id:");
        int Id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Sender Name:");
        String sender=sc.nextLine();
        System.out.println("Enter Receiver Name:");
        String receiver=sc.nextLine();
        System.out.println("Enter Source:");
        String source=sc.nextLine();
        System.out.println("Enter Destination:");
        String destination=sc.nextLine();
        System.out.println("Weight:");
        double weight=sc.nextDouble();
        courier.add(new Courier(Id,sender,receiver,source,destination,weight));
        System.out.println("Courier added successfully!");

    }
    public void viewCouriers(ArrayList<Courier>courier){
        if(courier.isEmpty()){
            System.out.println("No couriers available.");
        }
        for(Courier c:courier){
            c.viewCourier();
           
        }
    }
    public void viewDeliveries(ArrayList<Deliverydetails>deliveries){
        if (deliveries.isEmpty()){
            System.out.println("No Deliveries");


        }
        for(Deliverydetails d:deliveries){
            d.viewDelivery();
        }

    }

    
}