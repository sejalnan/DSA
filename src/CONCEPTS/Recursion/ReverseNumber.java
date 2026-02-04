package CONCEPTS.Recursion;
import java.util.Scanner;

public class ReverseNumber{
    static int sum =0;
    static void reverseNum(int number){

        if(number ==0) return ;
        int rem=number%10;
        sum=sum *10+ rem;
        reverseNum(number/10);
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a Number Please: ");
        int number=sc.nextInt();
        reverseNum(number);
        System.out.println("Reverse Number is  : "+sum);

    }
}