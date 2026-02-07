package JAVA.Arrays;

import java.util.Scanner;

public class FactorialTrailingZeros
{
    static int count =0;
    static int res=0;
   public static void main()
   {
       System.out.print("enter number: ");

       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int res= fact(n);
       System.out.println(res);

       while(res >0)
       {
           if(res % 10==0){

               count++;

               res=res/10;

           }


       }


       System.out.println(count);


   }


      public static int fact(int n)
        {
            return factAns(n);
        }
       public  static int factAns(int n)
        {
            if(n<=1)
                return 1;
            else
            {
                return  n * fact(n-1);
            }
        }



    }

