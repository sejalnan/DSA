import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Please enter a String: ");
        String str =obj.nextLine();
        int i=0;
        int j=str.length()-1;
        if(str.length()==0){
            System.out.println(str +" is not palindrome");
        }
        while(i!=j)
        {
            if(str.charAt(i)!=str.charAt(j))
            {
                System.out.println(str+" is not Palindrome");
                return;
            }
            else{
                System.out.println(str+"is Palindrome");
                break;
            }

        }

    }
}