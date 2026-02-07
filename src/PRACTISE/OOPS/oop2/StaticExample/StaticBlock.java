package OOPS.oop2.StaticExample;

public class StaticBlock {
    static  int  a=8;
    static  int b;

    //static block run only once when the first object is created
    static {
        System.out.println("This is Static Block");
        b=90;
    }

    static void main() {
        StaticBlock obj=new StaticBlock();
        System.out.println(StaticBlock.a + StaticBlock.b); // static variable can access only by using Class name
    }
}
