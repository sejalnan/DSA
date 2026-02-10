package PRACTISE.OOPS.oop3.Polymorphism;

public class ToString {
    int a;

    ToString(int a){
        this.a=a;
    }

    @Override
    public String toString() {
        return "ToString{" +
                "a=" + a +
                '}';
    }

    static void main() {
        ToString obj=new ToString(56);

        System.out.println(obj);

    }


}
