import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class LeadingZero
{

    public static void main(String[] args)
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string please..");
        String str =sc.nextLine();
        int i=0;

        while(i< str.length() && str.charAt(i)!=0)
        {
            i++;
        }
        String output=str.substring(0,str.length());
        System.out.println("Output: " +output);
    }



}
 