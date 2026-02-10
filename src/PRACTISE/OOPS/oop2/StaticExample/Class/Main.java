package PRACTISE.OOPS.oop2.StaticExample.Class;

public class Main {
     public static void main(String[] args) {

    hello(); //static method do not need object to run itself.

    Main obj=new Main();
    obj.fun();

     }


    static void hello(){
        System.out.println("hii");

        Main obj =new Main();
        obj.greeting(); // it is non-static method which can not run without object
    }


     void greeting(){
         System.out.println("hello");
     }


     void fun(){
         greeting(); //here both the function are non-static henced it is allowed
     }



}
