import java.util.*;

public class CourierMain {

    public static void main(String[] args) {

        ArrayList<Courier> couriers = new ArrayList<>();
        ArrayList<Deliverydetails> deliveries = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        CourierService cs = new CourierService();
        Customer customer = new Customer();

        int choice, option;

        while (true) {

            System.out.println(" COURIER MANAGEMENT SYSTEM ");
            System.out.println("1. Courier Service");
            System.out.println("2. Customer");
            System.out.println("3. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    do {
                        System.out.println("1. Add Courier");
                        System.out.println("2. View Couriers");
                        System.out.println("3. View Deliveries");
                        System.out.println("4. Back");

                        option = sc.nextInt();

                        switch (option) {

                            case 1:
                                cs.addCourier(couriers, sc);
                                break;

                            case 2:
                                cs.viewCouriers(couriers);
                                break;

                            case 3:
                                cs.viewDeliveries(deliveries);
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println("Invalid Option");
                        }

                    } while (option != 4);

                    break;

                case 2:

                    do {
                        System.out.println("1. View Couriers");
                        System.out.println("2. Book Courier");
                        System.out.println("3. Back");

                        option = sc.nextInt();

                        switch (option) {

                            case 1:
                                cs.viewCouriers(couriers);
                                break;

                            case 2:
                                customer.bookCourier(deliveries, sc);
                                break;

                            case 3:
                                break;

                            default:
                                System.out.println("Invalid Option");
                        }

                    } while (option != 3);

                    break;

                case 3:
                    System.out.println("Thank You");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
} 