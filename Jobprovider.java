import java.util.*;
public class Jobprovider {
    public void addJob(ArrayList<Job>jobs,Scanner sc){
        System.out.println("enter job id");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("enter job role");
        String role=sc.nextLine();
        System.out.println(" enter salary in LPA");
        int salary=sc.nextInt();
        sc.nextLine();
        System.out.println("enter job skills");
        String skill=sc.nextLine();
        System.out.println("enter company");
        String company=sc.nextLine();
        System.out.println("enter year ");
        int year=sc.nextInt();
        jobs.add(new Job (id,role,salary,skill,company,year));
        System.out.println("job added successfully");
        System.out.println(" .....................");

    }
    public void viewJobs(ArrayList<Job>jobs){
        if(jobs.isEmpty()){
            System.out.println("No jobs");
        }
        
            for(Job j:jobs){
                j.viewjob();
            }
        }
        public void viewApplicants(ArrayList<Applicantdetails>applicantions){
            for(Applicantdetails ap:applicantions){
                ap.viewapplicant();
            }
            if(applicantions.isEmpty()){
                System.out.println("No applications");
                System.out.println("....................");
            }
            
        }
    }