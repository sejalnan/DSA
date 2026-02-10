package PRACTISE.Strings.Questions;

import java.util.Scanner;

public class RemoveChar {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String: ");
        String str=sc.next();

        remove("",str);

        System.out.println("Method 2 : "+skip(str));

    }

     static void remove( String p, String up){

        if(up.isEmpty()){
            System.out.println("Answer: " +p);
            return;
        }

        char ch = up.charAt(0);

        if(ch=='a'){
            remove(p,up.substring(1));
        }else {
            remove(p+ch,up.substring(1));
        }

    }

    static String skip(  String up){

        if(up.isEmpty()){

            return "";
        }

        char ch = up.charAt(0);

        if(ch=='a'){
            return skip(up.substring(1));
        }else {
           return ch + skip(up.substring(1));
        }

    }
}
