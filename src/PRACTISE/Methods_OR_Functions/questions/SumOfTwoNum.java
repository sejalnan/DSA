package PRACTISE.Methods_OR_Functions.questions;

import java.util.Scanner;

public class SumOfTwoNum {
    public static void main(String[] args)
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number 1: ");
        int a=sc.nextInt();
        System.out.println("Enter Number 2: ");
        int b=sc.nextInt();
        int sum=sumTwo(a,b);
        System.out.println("The sum of num1 and num2 is "+sum);

    }
    static int sumTwo(int a ,int b)
    {
        return a+b;
    }


}