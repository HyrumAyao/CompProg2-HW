// CSCI185
// INSERT NAMES HERE DJSFSIJDFGJDS##($($((#((#))))))
// Homework Assignment #2: Composition & Inheritance

class Department{

    private Professor chair;
    // note must maintain privacy for arrays
    private Professor[] faculty;  //inherits from Professor class
    private Course[] courses;  //inherits from Professor class
    // does department need a department name?

    /**
     * Class Invariance:
     * FOLLOWING VAR CASES PROHIBITED:
     * empty chair, null Professor_List_PLACEHOLDER, null Courses_List_PLACEHOLDER
     * @param chair non-null, non-empty string
     * @param faculty non-null array
     * @param courses non-null array
     */

    //full load const
    // note to self, inconsistent naming between plural and __list naming
    public Department(Professor chair, Professor[] faculty, Course[] courses){
        // NOTE DO ARRAY NULL CHECK OR CRASH
        if (faculty == null || courses == null) {
            System.out.println("Null Professor/Courses list");
            System.exit(0);
        }
        this.chair = chair;

        this.faculty = new Professor[faculty.length];
        for (int i = 0; i < faculty.length; i++) {
            // NULL CHECK FOR ARRAY CASE CRASH (should have already checked so no message)
            if (faculty[i] != null) {
                this.faculty[i] = new Professor(faculty[i]);
            }
        }

        this.courses = new Course[courses.length];
        for (int i = 0; i < courses.length; i++) {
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
        if (dept.faculty != null) {
            this.faculty = new Professor[dept.faculty.length];
            for (int i = 0; i < dept.faculty.length; i++) {
                // null check in case specific list[i] element is null
                if (dept.faculty[i] != null) {
                    this.faculty[i] = new Professor(dept.faculty[i]);
                }
            }
        } else {
            // if null, then create empty Professor list
            this.faculty = new Professor[0];
            System.out.println("Empty faculty list created...");
        }

        if (dept.courses != null) {
            this.courses = new Course[dept.courses.length];
            for (int i = 0; i < dept.courses.length; i++) {
                if (dept.courses[i] != null) {
                    this.courses[i] = new Course(dept.courses[i]);
                }
            }
        } else {
            this.courses = new Course[0];
            System.out.println("Empty course list created...");
        }
    }

    /* Accessors, mutators */
    public Professor getChair(){
        return this.chair;
    }

    // for encapsulation, only copy of list returned
    public Professor[] getProfessorList(){
        Professor[] tmpList = new Professor[this.faculty.length];
        for (int i = 0; i < this.faculty.length; i++) {
            tmpList[i] = new Professor(this.faculty[i]);
        }
        return tmpList;
    }

    public Course[] getCourseList(){
        Course[] tmpList = new Course[this.courses.length];
        for (int i = 0; i < this.courses.length; i++) {
            tmpList[i] = new Course(this.courses[i]);
        }
        return tmpList;
    }

    public void setChair(Professor chair){
        this.chair = chair;
    }

    public void setProfessorList(Professor[] faculty){
        this.faculty = new Professor[faculty.length];
            for (int i = 0; i < faculty.length; i++) {
                this.faculty[i] = new Professor(faculty[i]);
            }
    }

    public void setCourseList(Course[] courses){
        this.courses = new Course[courses.length];
            for (int i = 0; i < courses.length; i++) {
                this.courses[i] = new Course(courses[i]);
            }
    }

    /* toString method */
    public String toString(){
        String output = "";

        output +=
                "Department Chair: " + this.getChair().getName()
                        + "\nFaculty: \n";
        for (int i = 0; i < this.faculty.length; i++) {
            output += this.faculty[i].toString()
                    + "\n";
        }
        output += "Courses: \n";
        for (int i = 0; i < this.courses.length; i++) {
            output += this.courses[i].toString()
                    + "\n";
        }

        return output;
    }
}