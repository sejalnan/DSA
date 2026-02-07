
package Basics;

import java.util.Scanner;

public class Countdigit
{
    public static void main(String[] args)
    {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num= obj.nextInt();
        int count=0;

        if(num==0){
            count++;
        }

        while(num>0){
            num= num/10;
            count++;
        }
        System.out.println("Digits: "+count);

    }

}