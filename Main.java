import java.util.Scanner;
//person
//teacher
//professor


public class Main{
    public static void main(String[] args){
        
        //Professor
        Professor  p1 = new Professor ("Professor james",23, "194783948", true, "3412", 3456, 5, "Computers","Science", true ) ;
        Professor  p1 = new Professor ("Professor Hagrid",34, "208495783", true, "422", 45363, 12, "Computers","Hardware", true ) ;
        Professor  p1 = new Professor ("Professor Snape",56, "38472890", true, "4356", 32346, 12, "Computers","Software", true ) ;
        Professor  p1 = new Professor ("Professor Bob",109, "485674893", false, "4211", 4356, 4, "History","Animals", false ) ;
        

        System.out.println(p1);

    }
}
