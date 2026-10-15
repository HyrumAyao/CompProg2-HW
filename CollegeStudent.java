public class CollegeStudent extends Student {
    private String major;
    private String grade;

    public CollegeStudent(String x, int y, String z, boolean w, String i, double d, String major, String grade) {
        super(x, y, z, w, i, d);
        this.major = major;
        this.grade = grade;

    }
    public CollegeStudent(String x, int y, String z, boolean w, String i, double d, CollegeStudent s){
        super(x, y, z, w, i ,d);
        if(s == null){
            System.out.println("Paradoxical error! Exiting.");
            System.exit(0);
        }

        this.major =s.major;
        this.grade = s.grade;

    }
    public void setMajor(String m1){
        this.major = m1;
    }
    public String getMajor() {
        return this.major;
    }
    public void setGrade(String g1){
        this.grade = g1;
    }
    public String getGrade(){
        return this.grade;
    }

    public String toString(){
        String s = super.toString();
        s +=  "\nStudent Major: " + this.major + "\n Student grade: " + this.grade;
        return s;
    }

}

