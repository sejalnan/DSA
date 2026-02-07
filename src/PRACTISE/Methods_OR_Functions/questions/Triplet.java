/*
Write a function to check if a given triplet is a Pythagorean triplet or not.
(A Pythagorean triplet is when the sum of the square of two numbers is equal 
to the square of the third number).
*/

package Methods_OR_Functions;

import java.util.Scanner;

public class Triplet{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter base: ");
        int b=sc.nextInt();
        System.out.print("Enter perpendicular: ");
        int p=sc.nextInt();
        System.out.print("Enter Hypoteneous: ");
        int h=sc.nextInt();

        if(PythagoreanTrilet(b,p,h)==true){
            System.out.println("The given numbers form a Triplet");
        }else{
            System.out.println("The given numbers does not form a Triplet");
        }

    }

    static boolean PythagoreanTrilet(int a,int b,int c){
        if(a * a + b * b == c * c){
            return true;
        }
        else return false;
    }
}



