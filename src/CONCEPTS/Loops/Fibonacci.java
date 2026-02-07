package Loops;

import java.util.Scanner;

public class Fibonacci {
   public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       System.out.print("Please enter a number: ");
       int n=sc.nextInt();
       int a=0,b=1;
       int i=2;

      do{
          if(n==0){
              System.out.print("The "+n+"th number is :"+a);
          }else{
              int temp=b;
              b=a+b;
              a=temp;
              i++;
          }

       }while(i<=n);
       System.out.print("The"+n+"th number is :"+b);


    }
}
