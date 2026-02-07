//try,try but don't cry

import java.util.Scanner;
public class Prime
{
    public static void main(String[] args)
    {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = obj.nextInt();
        if(num==0 || num==1)
        {
            System.out.println(num+" is not prime number");
        }

        for ( int i=2;i<num-1;i++)
        {
                if(num%i==0)
                {
                    System.out.println(num+" is not prime number");

                }
                else
                {
                    System.out.println(num+" is prime number");
                }

        }



    }

}

//Reverse an array