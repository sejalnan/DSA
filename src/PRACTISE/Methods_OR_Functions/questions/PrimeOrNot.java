/*
QUESTION: Define a method to find out if a number is prime or not.
 */

package Methods_OR_Functions;

import java.util.Scanner;

public class PrimeOrNot {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num=sc.nextInt();
        if(isPrime(num)==true)
        {
            System.out.println("Prime.");
        }else{
            System.out.println("Not Prime.");
        }


    }
    static boolean isPrime(int n){
        if(n<2){
            return false;
        }
        int i=2;
        while(n>i)
        {
            if(n%i==0){ return false;}
            i++;

        }
        return true;
    }
}
