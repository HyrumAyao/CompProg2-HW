class collegeStudent extends Student{
    private String major;
    private String grade;

    public collegeStudent(String name, boolean isAlive, int age, String ssn, String stu_id, double gpa, String major, String grade){
        super(name, isAlive, age, ssn, stu_id, gpa);
        this.major = major;
        this.grade = grade;
    }
}