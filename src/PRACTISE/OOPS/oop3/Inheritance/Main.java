package PRACTISE.OOPS.oop3.Inheritance;

public class Main {
    static void main() {
        Box box=new Box();
        System.out.println(box.l+" "+box.w+" "+ box.h);

        Box box2=new Box(43);
        System.out.println(box2.h+" "+box2.l);

        BoxWeight b1=new BoxWeight(1,2,3,4);

        BoxPrice b2=new BoxPrice(1,2);
        System.out.println(b2.weight);

        BoxPrice b3=new BoxPrice(1,2,34,5,6);
        System.out.println(b3);

        BoxColor b4=new BoxColor(3,"Navy-Blue");
        System.out.println(b4.color);

    }
}
