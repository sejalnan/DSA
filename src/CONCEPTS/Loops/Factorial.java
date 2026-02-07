package Loops;

import java.util.Scanner;

public  class Factorial {

    public static void main() {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num=sc.nextInt();
        int res=factorial(num);
        System.out.print("Factorial of Number '" +num +"'is:"+res);

    }

    public static int factorial(int num){
        int fact=1;
        for(int i=1;i<=num;i++){
            fact=fact*i;
        }
        return fact;
    }
}
