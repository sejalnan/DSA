/*
Write a function that returns the sum of first n natural numbers.
 */

package Methods_OR_Functions;

import java.util.Scanner;

public class SumOfnNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num=sc.nextInt();
        System.out.println("The Sum Of "+num+" numbers is: "+sum(num));
    }
    static int sum=0;
    static int sum(int n){
        sum=(n*(n+1))/2;
        return sum;
    }
}
