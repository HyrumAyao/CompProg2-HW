// CSCI185
// INSERT NAMES HERE DJSFSIJDFGJDS##($($((#((#))))))
// Homework Assignment #2: Composition & Inheritance

class Course{
    private String courseName;
    private Professor instructor;
    private collegeStudent_PLACEHOLDER[] studentList;

    /**
    * Class Invariance: 
    * FOLLOWING VAR CASES PROHIBITED:
    * empty chair, null Professor_List_PLACEHOLDER, null Courses_List_PLACEHOLDER
    * @param instructor non-null, non-empty string
    * @param studentList non-null array
    * @param courseName non-null array
    */

    public Course(String courseName, Professor instructor, collegeStudent_PLACEHOLDER[] studentList){
        this.courseName = courseName;
        this.instructor = instructor;

        // new collegeStudent_PLACEHOLDER array for deep copy
        this.studentList = new collegeStudent_PLACEHOLDER[studentList.length];
        for (int i = 0; i < studentList.length; i++) {
            this.studentList[i] = new collegeStudent_PLACEHOLDER(studentList[i]);
        }
    }

    public Course(Course c){
        if (isValidInput(c)){
            this.courseName = c.courseName;
            this.instructor = c.instructor;

            this.studentList = new collegeStudent_PLACEHOLDER[c.studentList.length];
            for (int i = 0; i < c.studentList.length; i++) {
                this.studentList[i] = new collegeStudent_PLACEHOLDER(c.studentList[i]);
            }
        }
    }

    private boolean isValidInput(Course c){
        if (c == null 
        || (c.instructor == null)
        || c.getCourseName().equals("")
        || c.studentList == null
        || c.studentList.length == 0)
        {
            System.out.println("Invalid input, exiting...");
            System.exit(0);
        }
        return true;
    }

    /* Accessors and mutators */
    public String getCourseName(){
        return this.courseName;
    }

    public Professor getInstructor(){
        return this.instructor;
    }

    //mutable, return copy
    public collegeStudent_PLACEHOLDER[] getStudentList(){
        collegeStudent_PLACEHOLDER[] tempList = new collegeStudent_PLACEHOLDER[this.studentList.length];
        for (int i = 0; i < tempList.length; i++) {
            tempList[i] = new collegeStudent_PLACEHOLDER(this.studentList[i]);
        }
        return tempList;
    }

    public void setInstructor(Professor instructor){
        this.instructor = instructor;
    }

    public void setCourseName(String courseName){
        this.courseName = courseName;
    }

    // create new array
    public void setStudentList(collegeStudent_PLACEHOLDER[] studentList){
        this.studentList = new collegeStudent_PLACEHOLDER[studentList.length];
            for (int i = 0; i < studentList.length; i++) {
                this.studentList[i] = new collegeStudent_PLACEHOLDER(studentList[i]);
            }
    }

    /* toString method */
    public String toString(){
        String output = "";

        output += 
          "Course Name: " + this.getCourseName() + " || " 
        + "Instructor: " + this.instructor.getName()+ " || " 
        + "List of Students: \n";
        // -------------NOTE: IF STUDENTS HAVE THEIR OWN TOSTRING, RETURN THAT IN LOOP INSTEAD --------
        for (int i = 0; i < this.studentList.length; i++) {
            output += "Name: " + this.studentList[i].getName() 
            + "ID: " +  this.studentList[i].getId() 
            + "GPA: " +  this.studentList[i].getGpa()
            + "Age: " +  this.studentList[i].getAge()
            + "\n";
        }
        return output;
    }

}