public class Courier {
    private int courierId;
    private String sender;
    private String receiver;
    private String source;
    private String destination;
    private double weight;
    public Courier(int courierId, String sender,String receiver,String source,String destination,double weight  ){
        this.courierId=courierId;
        this.sender=sender;
        this.receiver=receiver;
        this.source=source;
        this.destination=destination;
        this.weight=weight;
    }
    public void viewCourier(){
        System.out.println("CourierId:"+this.courierId);
        System.out.println("Sender:"+this.sender);
        System.out.println("receiver:"+this.receiver);
        System.out.println("source:"+this.source);
        System.out.println("destination:"+this.destination);
        System.out.println("weight:"+this.weight);
    }
    public int getCourierId(){
        return courierId;

    }


    
}