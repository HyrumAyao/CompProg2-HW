import java.util.Scanner;
//person
//teacher
//professor


public class Main{
    public static void main(String[] args){
        
        //Professor
        Professor  p1 = new Professor ("Professor james",23, "194783948", true, "3412", 3456, 5, "Computers","Science", true ) ;
        Professor  p2 = new Professor ("Professor Hagrid",34, "208495783", true, "422", 45363, 12, "Computers","Hardware", true ) ;
        Professor  p3 = new Professor ("Professor Snape",56, "38472890", true, "4356", 32346, 12, "Computers","Software", true ) ;
        Professor  p4 = new Professor ("Professor Bob",109, "485674893", false, "4211", 4356, 4, "History","Animals", false ) ;

        //Student
        collegeStudent s1 = new collegeStudent ("Harry Potter", 17, 483957849, true, "3748", 3.4, "CSCI", "B");
        collegeStudent s2 = new collegeStudent ("Hermione", 17, 378593859, true, "1234", 3.7, "CSCI", "A");
        collegeStudent s3 = new collegeStudent ("Ron", 18, 123456789, true, "4321", 3.9, "CSCI", "A");
        collegeStudent s4 = new collegeStudent ("Jeanie", 16, 940389487, true, "1111", 3.3, "CSCI", "B-");
        collegeStudent s5 = new collegeStudent ("Frank", 20, 475837574, true, "3434", 3.2, "CSCI", "B-");
        

        System.out.println(p1);

    }
}
