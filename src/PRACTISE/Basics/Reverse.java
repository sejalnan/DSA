
import java.util.Scanner;

public class Reverse
{
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num= obj.nextInt();
        int reverse=0;

        while(num>0){
           int ld=num%10;
           reverse=reverse*10+ld;
           num=num/10;
        }
        System.out.println("Reverse Number is: "+reverse);
    }

}