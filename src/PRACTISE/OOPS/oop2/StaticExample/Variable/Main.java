import OOPS.oop2.StaticExample.Variable.Human;

public static void main(String[] args) {

    Human h1=new Human(21,"abc",45000,true);
    Human h2=new Human(21,"mno",80000,false);
    Human h4=new Human(21,"srt",80000,false);

    System.out.println(h1.population);  //not prefered

    System.out.println(Human.population); //preferred

    //Why 2nd is preferred because the property population does not depend on the particular object. It is common to all the classes.
}
