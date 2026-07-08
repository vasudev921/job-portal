public class Deliverydetails {
    private String coustomername;
    private long phone;
    private int courierId;
    private String status;
    public Deliverydetails(String coustomername,long phone,int courierId,String status){
        this.coustomername=coustomername;
        this.phone=phone;
        this.courierId=courierId;
        this.status=status;



    }
    public void viewDelivery(){
        System.out.println("customername:"+this.coustomername);
        System.out.println("phone:"+this.phone);
        System.out.println("courierId:"+this.courierId);
        System.out.println("status:"+this.status);
        System.out.println("........................");
    }
    
}