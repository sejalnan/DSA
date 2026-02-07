package Loops;

import java.util.Scanner;

public class EnterZero {

    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int sum=0;
        int n;

        do{
            n=sc.nextInt();
            sum+=n;
        }while(n!=0);


        System.out.println("Sum of Numbers : "+sum);
    }
}


