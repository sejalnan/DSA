package PRACTISE.OOPS.oop3.Inheritance;

public class BoxWeight extends Box{
    double weight;

    public BoxWeight(double weight) {
        this.weight = weight;
    }

    public BoxWeight(double l, double w, double h, double weight) {
        super(l, w, h);
        this.weight = weight;
    }

    public BoxWeight(double side, double weight) {
        super(side);
        this.weight = weight;
    }

    public BoxWeight(Box old, double weight) {
        super(old);
        this.weight = weight;
    }

    BoxWeight(BoxWeight other){
        super(other);
        this.weight= other.weight;
    }
    BoxWeight(){

        this.weight= -1;
    }
}

