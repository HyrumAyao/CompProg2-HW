public class Person {
    //Instance variables
    private String name;
    private int age;
    private String ssn;
    private boolean alive;

    //Constructors
    //
    public Person(String name, int age,  String ssn, boolean alive) {
        // fully loaded constructor
        this.age = age;
        this.name = name;
        this.ssn = ssn;
        this.alive = alive;

    }
    //copy constuctor
    public Person(Person p){
        if(p == null || p.name.equals("") || p.age<0 || p.ssn.equals("")){
            System.out.println("Invalid person object! Please check again");
            System.exit(0);
        }
        this.name = p.name;
        this.age = p.age;
        this.ssn = p.ssn;
        this.alive =  p.alive;
    }
    //no arg constructor
    Person(){}

    //Set
    public void setAge(int a){
        this.age = a;
    }
    public void setName(String n){
        this.name =n;
    }
    public void setSsn( String s){
        this.ssn =s;
    }
    public void setAlive(boolean alive1){
        this.alive = alive1;
    }

    //Get
    public int getAge(){
        return this.age;
    }
    public String getName(){
        return this.name;
    }
    public String getSsn(){
        return this.ssn;
    }
    public boolean getAlive(){
        return this.alive;
    }

    //to string method
    public String toString(){
        String str = "";
        str +=  "\nPerson Info: \n\nName: " + this.name + "\n Age: " + this.age + "\n SSN: " + this.ssn +
                "\n Living: " + this.alive;
        return str;
    }
}
