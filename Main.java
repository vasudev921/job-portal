import java.util.ArrayList;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        ArrayList<Job> jobs = new ArrayList<>();
        ArrayList<Applicantdetails> applications = new ArrayList<>();
        Scanner sc= new Scanner(System.in);
        Jobprovider jp = new Jobprovider();
        Applicant app = new Applicant();
        
        while(true){
            System.out.println("Welcome to Job Portal");
            System.out.println("Enter an option:");
            System.out.println("1==>Job provider");
            System.out.println("2==> Job seeker");
            System.out.println("3==>Exit");
            int choice = sc.nextInt();
             int option;
            switch(choice){
                
                case 1:
                   
                    do{
                    System.out.println("Enter an option:");
                    System.out.println("1==> Add Job");
                    System.out.println("2==> view Jobs");
                    System.out.println("3==>applications");
                    System.out.println("4==>back");
                    option = sc.nextInt();
                    switch(option){
                        case 1:
                            jp.addJob(jobs,sc);
                            break;
                            case 2:
                                jp.viewJobs(jobs);
                                break;
                                case 3:
                                    jp.viewApplicants(applications);
                                break;
                               // case 4:
//return;
                            default:
                                System.out.println("Enter valid option");
                                break;
                    
                    }
                }while(option!=4);
               
                break;
                case 2:
                    do{
                        System.out.println("1==> view jobs");
                        System.out.println("2==> filter by year");
                    System.out.println("3==>Apply for job");
                    System.out.println("4==>back");
                    option = sc.nextInt();
                    switch(option){
                        case 1:
                            jp.viewJobs(jobs);
                            break;
                        case 2:
                            app.filterByYear(jobs,sc);
                            break;
                        case 3:
                           app.seekerApplications(applications,sc);
                            break;
                        //case 4:
                           // return;
                        default:
                            System.out.println("Enter valid option");
                            break;
                    }
                    }while(option!=4);
                case 3:
                    System.out.println("thank you");
                  return;
                default:
                    System.out.println("Enter valid option");
                   
            }
        }
    }
}