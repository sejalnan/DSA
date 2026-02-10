package PRACTISE.OOPS.oop3.Polymorphism;

public class Main {
    static void main(String[] args) {

        //Compile Time :-methods with same name but no. of
        //argument ,return type ,ordering can be different
        Sum s=new Sum();

        System.out.println("Sum of 2 Numbers: "+s.sum(2,3));

        System.out.println("Sum of 3 Numbers: "+s.sum(5.9,4,2));

        Shape shape=new Shape();
        Shape square=new Square();
        Shape circle=new Circle();
        Shape triangle=new Triangle();

        shape.area();
        circle.area();
        square.area();
        triangle.area();

    }
}
