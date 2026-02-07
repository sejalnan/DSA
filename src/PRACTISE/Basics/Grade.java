//IF-ELSE STATEMENT
import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Please Enter Your Marks: ");
        int num = obj.nextInt();

        if(num>=90)
        {
            System.out.println("Grade:A");
        }
        else if(num>=70 && num<89)
        {
            System.out.println("Grade:B");
        }
        else if(num>=50 && num<69)
        {
            System.out.println("Grade:C");
        }
        else if(num>=35 && num<49)
        {
            System.out.println("Grade:D");
        }
        else{
            System.out.println("Failed");
        }







    }

}