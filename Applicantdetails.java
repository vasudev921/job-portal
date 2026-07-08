public class Applicantdetails {
    private String name;
    private long phno;
    private String email;
    private int passedout;
    private double cgpa;
    private int jobid;
    public Applicantdetails(String name,long phno,String email,int passedout,double cgpa,int jobid){
        this.name=name;
        this.phno=phno;
        this.email=email;
        this.passedout=passedout;
        this.cgpa=cgpa;
        this.jobid=jobid;
    }
    public void viewapplicant(){
        System.out.println("Applicant name: "+this.name);
        System.out.println("Phone number: "+this.phno);
        System.out.println("Email id: "+this.email);
        System.out.println("Passed out year: "+this.passedout);
        System.out.println("CGPA: "+this.cgpa);
        System.out.println("Job id applied for: "+this.jobid);
    }
    
    
}