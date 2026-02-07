/*
Define a method that returns the product of two numbers entered by user.
Write a program to print the sum of two numbers entered by user by
defining your own method.
 */

package Methods_OR_Functions;
import java.util.Scanner;
import static java.lang.Math.PI;

public class Circle {
    public static  void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Radius: ");
        int r = sc.nextInt();
        double c=circumference(r);
        System.out.print("Circumference: "+c);
        double a=area(r);
        System.out.println();
        System.out.print("Area: "+a);



    }

    private static double area(int r) {
        return PI*r*r;
    }

    static double circumference(int r){
        return 2*PI*r;
    }
}
