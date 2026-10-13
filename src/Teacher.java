public class Teacher extends Person {
    //instance variables
    private String id;
    private int monthly_salary;
    private int years_prof;

//constructor
    public Teacher(String name, int age, String ssn, boolean alive, String id1, int monthly_salary1, int years_prof1) {
        super(name, age, ssn, alive);
        this.id = id1;
        this.monthly_salary = monthly_salary1;
        this.years_prof = years_prof1;
    }
//no arg constructor
    Teacher() {
    }


    //Set
    public void setId(String id1) {
        this.id = id1;
    }

    public void setMonthly_salary(int monthly_salary1) {
        this.monthly_salary = monthly_salary1;
    }

    public void setYears_prof(int years_prof1) {
        this.years_prof = years_prof1;
    }

    //get
    public String getId() {
        return this.id;
    }

    public int getMonthly_salary() {
        return this.monthly_salary;
    }

    public int getYears_prof() {
        return this.years_prof;
    }

    public String toString() {
        String s = "";
        s += super.toString() + "\n" + "ID: " + this.id + ", Monthly Salary: " + this.monthly_salary + ", Years in Profession: " + this.years_prof;
        return s;
    }

}



