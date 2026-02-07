package Loops;

import java.util.Scanner;

public class Occurance {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();
        System.out.print("Enter the occurant_digit: ");
        int digit=sc.nextInt();
        int c=0;

        while(n>0){
            int rem=n%10;
            if(rem==digit){
                c++;
            }
            n=n/10;
        }
        System.out.println("The Occurance of "+digit+" is:"+c);


    }

}