// CSCI185
// INSERT NAMES HERE DJSFSIJDFGJDS##($($((#((#))))))
// Homework Assignment #2: Composition & Inheritance

public class Department{

    private Professor chair;
    // note must maintain privacy for arrays
    private Professor_List_PLACEHOLDER[] faculty;  //inherits from Professor class
    private Courses_List_PLACEHOLDER[] courses;  //inherits from Professor class

    /**
    * Class Invariance: 
    * FOLLOWING VAR CASES PROHIBITED:
    * empty chair, null Professor_List_PLACEHOLDER, null Courses_List_PLACEHOLDER
    * @param chair non-null, non-empty string
    * @param Professor_List_PLACEHOLDER non-null array
    * @param Courses_List_PLACEHOLDER non-null array
    */

    //full load const
    public Department(Professor chair, Professor_List_PLACEHOLDER[] listStudents, Courses_List_PLACEHOLDER[] courses){
        // NOTE DO ARRAY NULL CHECK OR CRASH
        if (Professor_List_PLACEHOLDER == null || Courses_List_PLACEHOLDER == null) {
            System.out.println("Null Professor/Courses list");
            System.exit(0);
        }
        this.chair = chair;

        this.faculty = new Professor[Professor_List_PLACEHOLDER.length];
            for (int i = 0; i < Professor_List_PLACEHOLDER.length; i++) {
                // NULL CHECK FOR ARRAY CASE CRASH (should have already checked so no message)
                if (faculty[i] != null) {
                    this.faculty[i] = new Professor(faculty[i]);
                }
            }

        this.courses = new Course[Courses_List_PLACEHOLDER.length];
            for (int i = 0; i < Courses_List_PLACEHOLDER.length; i++) {
                if (courses[i] != null) {
                    this.courses[i] = new Course(courses[i]);
                }
            }
    }

    // copy const.
    public Department(Department dept){
        // NULL CHECK FOR DEPT PARAMETER
        if (dept == null) {
            System.out.println("Null dept object");
            System.exit(0);
        }

        // empty chair string check
        // note to self, triple if checks is low readability
        if (!chair.equals("")){
            this.chair = dept.chair;
        }
        
        // if list not null, create deep copy of dept's list
        if (dept.Professor_List_PLACEHOLDER != null) {
            this.Professor_List_PLACEHOLDER = new Professor[dept.Professor_List_PLACEHOLDER.length];
            for (int i = 0; i < dept.Professor_List_PLACEHOLDER.length; i++) {
                // null check in case specific list[i] element is null
                if (dept.Professor_List_PLACEHOLDER[i] != null) {
                    this.Professor_List_PLACEHOLDER[i] = new Professor(dept.Professor_List_PLACEHOLDER[i]);
                }
            }
        } else {
            // if null, then create empty Professor list
            this.Professor_List_PLACEHOLDER = new Teacher[0];
            System.out.println("Empty professor list created...");
        }

        if (dept.Courses_List_PLACEHOLDER != null) {
            this.Courses_List_PLACEHOLDER = new Course[dept.Courses_List_PLACEHOLDER.length];
            for (int i = 0; i < dept.Courses_List_PLACEHOLDER.length; i++) {
                if (dept.Courses_List_PLACEHOLDER[i] != null) {
                    this.Courses_List_PLACEHOLDER[i] = new Course(dept.Courses_List_PLACEHOLDER[i]);
                }
            }
        } else {
            this.Courses_List_PLACEHOLDER = new Course[0];
            System.out.println("Empty course list created...");
        }
    }

    /* Accessors, mutators */
    public Professor getChair(){
        return this.chair;
    }

    // for encapsulation, only copy of list returned
    public Professor[] getProfessorList(){
        Professor[] tmpList = new Professor[this.Professor_List_PLACEHOLDER.length];
        for (int i = 0; i < this.Professor_List_PLACEHOLDER.length; i++) {
            tmpList[i] = new Professor(this.Professor_List_PLACEHOLDER[i]);
        }
        return tmpList;
    }

    public Course[] getCourseList(){
        Course[] tmpList = new Course[this.Courses_List_PLACEHOLDER.length];
        for (int i = 0; i < this.Courses_List_PLACEHOLDER.length; i++) {
            tmpList[i] = new Course(this.Courses_List_PLACEHOLDER[i]);
        }
        return tmpList;
    }

    /* toString method */
    public String toString(){
        String output = "";

        output += 
          "Department of :" + this.getChair() + " || " 
        + "Faculty: \n";
        for (int i = 0; i < this.Professor_List_PLACEHOLDER.length; i++) {
            output += this.Professor_List_PLACEHOLDER[i].toString()
            + "\n";
        }
        output += "Courses: \n";
        for (int i = 0; i < this.Courses_List_PLACEHOLDER.length; i++) {
            output += this.Courses_List_PLACEHOLDER[i].toString()
            + "\n";
        }

        return output;
    }

    public static void main(String[] args) {
        // Note: Where should main method be contained? 
    }

}