package PRACTISE.OOPS.oop3.Inheritance;

public class BoxPrice extends BoxWeight{

    double price;

   BoxPrice() {

        this.price = -1;
    }

    public BoxPrice(double price,double weight) {
        super(weight);
        this.price = price;
    }

    BoxPrice(BoxPrice other){
        super(other);
        this.price=other.price;

    }

    BoxPrice(double l,double h,double w,double weight,double price){
        super(l,h,w,weight);
        this.price=price;
    }

}
