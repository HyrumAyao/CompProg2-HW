
public class Main{
    public static void main(String[] args){
        //Professor [] for 1st department
        //Professor
        Professor[] p = new Professor[3];
        p[0] = new Professor ("Eleanor Chance ", 23, "194783948", true, "3412", 3456, 5, "English","Writing", true) ;
        p[1] = new Professor ("Marcus Sterling", 34, "208495783", true, "422", 45363, 12, "Computers","Hardware", true) ;
        p[2] = new Professor ("Naomi Chen ", 56, "38472890", true, "4356", 32346, 12, "Computers","Software", true ) ;

        //Professor [] for 2nd department
        Professor[] p2 = new Professor[3];
        p2[0] = new Professor ("James Sunderland", 23, "194783948", true, "3412", 3456, 5, "English","Writing", true) ;
        p2[1] = new Professor ("Professor Trump" ,55, "456789089", true, "4567", 89363, 15, "Buisness","Math", true) ;
        p2[2] = new Professor ("Severus Nate", 56, "343423234", true, "5678", 33346, 10, "Computers","Software", true) ;

        //Student[] for 1st department
        //Student
        CollegeStudent[] s = new CollegeStudent[4];
        s[0] = new CollegeStudent ("Harry Potter", 17, "483957849", true, "3748", 3.4, "CSCI", "B");
        s[1] = new CollegeStudent ("Hermione Granger", 17, "378593859", true, "1234", 3.7, "CSCI", "A");
        s[2] = new CollegeStudent ("Ron Weasley", 18, "123456789", true, "4321", 3.9, "CSCI", "A");
        s[3] = new CollegeStudent ("Jeanie", 16, "940389487", true, "1111", 3.3, "CSCI", "B-");
        //Student arrays 2
        CollegeStudent[] s2 = new CollegeStudent[4];
        s2[0] = new CollegeStudent ("Bill Billington", 20, "957849847", true, "0989", 3.3, "CSCI", "B");
        s2[1] = new CollegeStudent ("Jermione", 17, "378593859", true, "1234", 3.7, "CSCI", "A");
        s2[2] = new CollegeStudent ("Michael Jaqueson", 34, "245654678", true, "3245", 3.8, "CSCI", "A");
        s2[3] = new CollegeStudent ("REDACTED", 16, "940389487", true, "4444", 3.3, "CSCI", "B-");

        //Student [] for 2nd department
        //Student[] 3
        CollegeStudent[] s3 = new CollegeStudent[4];
        s3[0] = new CollegeStudent ("Tommy Shields", 17, "546789342", true, "6578", 3.3, "History", "B");
        s3[1] = new CollegeStudent ("Analia Byrd", 17, "378593859", true, "1234", 3.7, "CSCI", "A");
        s3[2] = new CollegeStudent ("Cristian Parrish", 18, "234565438", true, "6587", 3.7, "CSCI", "A");
        s3[3] = new CollegeStudent ("Tiana Morrow", 16, "940389487", true, "1111", 3.3, "CSCI", "B-");
        //Student [] 4
        CollegeStudent[] s4 = new CollegeStudent[4];
        s4[0] = new CollegeStudent ("Julian Vance", 18, "657903456", true, "6790", 3.4, "History", "B");
        s4[1] = new CollegeStudent ("Derrick Skinner", 18, "378593859", true, "2416", 3.8, "CSCI", "A");
        s4[2] = new CollegeStudent ("Mikey", 19, "768594930", true, "8504", 3.6, "Math", "A");
        s4[3] = new CollegeStudent ("Fiona Higgins", 21, "089786754", true, "2278", 3.2, "EENG", "B-");

        //Courses
        Course[] c = new Course[2];
        c[0] = new Course("Math 136", p[0], s);
        c[1] = new Course("English 101", p[2], s2);

        //Courses for 2nd Department
        Course[] c2 = new Course [2];
        c2[0] = new Course ("Math 170", p2[1], s3);
        c2[1] = new Course ("Ixian 4672",p2[0], s4);

        //Department
        Department[] d1 = new Department[2];
        d1[0] = new Department(p[0], p,c);
        //next Department
        d1[1] = new Department(p2[0], p2,c2);

        //output
        System.out.println(d1[0].toString());
        System.out.println(d1[1].toString());
    }
}
