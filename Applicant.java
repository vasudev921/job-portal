import java.util.*;
public class Applicant {
   
    public void seekerApplications(ArrayList<Applicantdetails> applications,Scanner sc){
        sc.nextLine();
        System.out.println("enter the name");
        String name=sc.nextLine();
        System.out.println("enter phno");
        long phno=sc.nextLong();
        sc.nextLine();
        System.out.println("enter email");
        String email=sc.nextLine();
        System.out.println("enter your passedout year");
        int passedout=sc.nextInt();
        System.out.println("enter your cgpa");
        double cgpa=sc.nextDouble();
        System.out.println("enter job id");
        int jobid=sc.nextInt();
        applications.add(new Applicantdetails(name,phno,email,passedout,cgpa,jobid));
        System.out.println("job applied successfully");
        System.out.println("....................");
    }
    public void filterByYear(ArrayList<Job>jobs,Scanner sc){
        System.out.println("enter year to filter");
        int year=sc.nextInt();
        boolean found=false;
        for(Job j:jobs){
            if(year==j.getyear()){
                j.viewjob();
                found=true;
            }
        }
        if(found==true){
            System.out.println("No jobs found....");
            System.out.println("....................");
        }
    }

    
}
