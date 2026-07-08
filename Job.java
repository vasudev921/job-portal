public class Job {
    private int id;
    private String role;
    private int salary;
    private String skills;
    private String company;
    private int year;
	public Job(int id,String role,int salary,String skills,String company,int year){
        this.id=id;
        this.role=role;
        this.salary=salary;
        this.skills=skills;
        this.company=company;
        this.year=year;
    }
    public void viewjob(){
        System.out.println("Job id: "+this.id);
        System.out.println("Job role: "+this.role);
        System.out.println("Salary in LAP: "+this.salary);
        System.out.println("Skills required: "+this.skills);
        System.out.println("Company name: "+this.company);
         System.out.println("Year of job: "+this.year);
         System.out.println(".................");
    }
    public int getyear(){
        return year;
    }
    
}
