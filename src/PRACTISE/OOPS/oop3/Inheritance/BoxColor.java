package PRACTISE.OOPS.oop3.Inheritance;

public class BoxColor extends BoxWeight{

    String color;

    BoxColor(){
        this.color=null;
    }

    public BoxColor(double weight, String color) {
        super(weight);
        this.color = color;
    }

    public BoxColor(BoxWeight other, String color) {
        super(other);
        this.color = color;
    }
}
