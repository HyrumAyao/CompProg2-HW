public class Person {
    private String name;
    private int age;
    private String ssn;
    private boolean alive;

    public Person(String n, int a, String s, boolean d){
        //fully loaded constructor
        this.name=n;
        this.age = a;
        this.ssn = s;
        this.alive = d;

    }
    public Person(Person p){
        if(p == null){
            System.out.println("Paradoxical error! Exiting.");
            System.exit(0);
        }

        this.name = p.name;
        this.age = p.age;
        this.ssn = p.ssn;
        this.alive = p.alive;
        //no arg
    }
    //setnget
    public void setName(String n1){
        this.name=n1;
    }
    public String getName(){
        return this.name;
    }
    public void setAge(int a1){
        this.age=a1;
    }
    public int getAge(){
        return this.age;
    }
    public void setSSN(String s1){
        this.ssn=s1;
    }
    public String getSSN(){
        return this.ssn;
    }
    public void setAlive(boolean d1){
        this.alive=d1;
    }
    public boolean getAlive(){
        return this.alive;
    }

    public String toString(){
        return "\nPerson Info: \n\nName: " + this.name + "\n Age: " + this.age + "\n SSN: " + this.ssn +
                "\n Living: " + this.alive;
    }
}
