public class Student extends Person{
    private String stu_id;
    private double GPA;

    public Student(String x, int y, String z, boolean w, String i, double g){
        super (x, y, z, w);

        this.stu_id = i;
        this.GPA = g;


    }
    public Student(String x, int y, String z, boolean w, Student s){
        super(x, y, z, w);
        if(s == null){
            System.out.println("Paradoxical error! Exiting.");
            System.exit(0);
        }

        this.stu_id = s.stu_id;
        this.GPA = s.GPA;

        //no arg
    }



    public void setID(String i1){
        this.stu_id =i1;
    }
    public String getID(){
        return this.stu_id;
    }
    public void setGPA(double g1){
        this.GPA=g1;
    }
    public double getGPA(){
        return this.GPA;
    }

    public String toString(){
        String s = super.toString();
        s += "\nStudent info: \nStudent ID: " + this.stu_id + "\n Student GPA: " + this.GPA;
        return s;
    }
}

