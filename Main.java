import java.util.Scanner;
//person
//teacher
//professor


public class Main{
    public static void main(String[] args){
        
        //Professor
        Professor[] p = new Professor[3];
        p[0] = new Professor ("Professor james",23, "194783948", true, "3412", 3456, 5, "Computers","Science", true ) ;
        p[1] = new Professor ("Professor Hagrid",34, "208495783", true, "422", 45363, 12, "Computers","Hardware", true ) ;
        p[2] = new Professor ("Professor Snape",56, "38472890", true, "4356", 32346, 12, "Computers","Software", true ) ;
       

        //Student
        collegeStudent[] s = new collegeStudent[4];
        s[0] = new collegeStudent ("Harry Potter", 17, 483957849, true, "3748", 3.4, "CSCI", "B");
        s[1] = new collegeStudent ("Hermione", 17, 378593859, true, "1234", 3.7, "CSCI", "A");
         s[2] = new collegeStudent ("Ron", 18, 123456789, true, "4321", 3.9, "CSCI", "A");
         s[3] = new collegeStudent ("Jeanie", 16, 940389487, true, "1111", 3.3, "CSCI", "B-");
        //Student arrays 2
        collegeStudent[] s2 = new collegeStudent[4];
        s2[0] = new collegeStudent ("Bill", 20, 957849847, true, "0989", 3.3, "CSCI", "B");
        s2[1] = new collegeStudent ("Hermione", 17, 378593859, true, "1234", 3.7, "CSCI", "A");
        s2[2] = new collegeStudent ("Michael", 34, 245654678, true, "3245", 3.8, "CSCI", "A");
        s2[3] = new collegeStudent ("Jeanie", 16, 940389487, true, "1111", 3.3, "CSCI", "B-");
        
        

        //Coarses
        Course[] c = new Course[2];
        c[1] = new Course("Math 136", p[0], s);
        c[2] = new Course("English 101", p[2], s2);

        //Department
        
        

        System.out.println(p1);

    }
}
