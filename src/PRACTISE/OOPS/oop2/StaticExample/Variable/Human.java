package OOPS.oop2.StaticExample.Variable;

//static Keyword
public class Human {

    int age;
    String name;
    int salary;
    boolean MarriedStatus;
    public static long population; //static variable

    public Human(int age, String name, int salary, boolean marriedStatus) {
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.MarriedStatus = marriedStatus;
        Human.population+=1;


    }

}

