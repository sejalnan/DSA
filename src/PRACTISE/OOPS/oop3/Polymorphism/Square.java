package PRACTISE.OOPS.oop3.Polymorphism;

public class Square extends Shape{


    //this  will run when the obj of Square is created
    //hence it is overriding the parent method

    //It is annotation used for check only that a method is overridden or not
    @Override
    void area(){
        System.out.println("It is Square Class..");
    }

}
