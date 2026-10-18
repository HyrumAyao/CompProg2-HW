public class Professor extends Teacher{
    //Instance variables
    private String specialty;
    private String research_area;
    private boolean tenured;
    //Constructor
    public Professor(String name, int age, String ssn, boolean alive, String id1, int monthly_salary1, int years_prof1, String specialty, String research_area, boolean tenured){
        super(name, age, ssn, alive, id1, monthly_salary1, years_prof1);
        this.specialty = specialty;
        this.research_area = research_area;
        this.tenured = tenured;
    }
    //no arg Constructor

    // NOTE: NEED COPY CONSTRUCTOR HERE, NO-ARG NOT NECESSARY
    //Copy Constructor
    public Professor(String name, int age, String ssn, boolean alive, String id1, int monthly_salary1, int years_prof1, Professor p){
        if(p == null){
            System.out.println("Invalid object. Code will stop here");
            System.exit(0);
        }
        super(name, age, ssn, alive, id1, monthly_salary1, years_prof1);
        this.specialty = p.specialty;
        this.research_area = p.research_area;
        this.tenured = p.tenured;
    }

    
    Professor(){}

    //Set
    public void setSpecialty(String specialty1){
        this.specialty = specialty1;
    }
    public void setResearch_area(String research_area1){
        this.research_area = research_area1;
    }
    public void setTenured(boolean tenured1){
        this.tenured = tenured1;
    }

    //get
    public String getSpecialty(){
        return this.specialty;
    }
    public String getResearch_area(){
        return this.research_area;
    }
    public boolean getTenured(){
        return this.tenured;
    }

    public String toString(){
        String s = "";
        s += super.toString() + "\n" + "Specialty: " + this.specialty + ", Research Area: " + this.research_area + ", Tenured: " + this.tenured;
        return s;
    }

}
