package PRACTISE.Methods_In_Java;

import java.util.Scanner;

public class SwapNums{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values of a and b: ");
        int a=sc.nextInt() ;
        int b=sc.nextInt() ;
        System.out.println("Before Swapping: a ="+a+" b ="+b);
        swapNums(a,b);


    }
    static void swapNums(int a ,int b){
        int temp =a;
        a=b;
        b=temp;
        System.out.println("After Swapping: a ="+a+" b ="+b);


    }
}