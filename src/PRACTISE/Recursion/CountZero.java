package CONCEPTS.Recursion;

import java.util.Scanner;

public class CountZero{

public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a Number Please: ");
    int number=sc.nextInt();

    System.out.println("Count of Zero's : "+countZero(number,0));
}

public static int countZero(int number, int count){
    if(number==0) return count;
    int lastDigit=number%10;

    if(lastDigit==0) return countZero(number/10,count+1);
    return countZero(number/10,count);
}
}
