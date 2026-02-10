package PRACTISE.Strings.Questions;

import java.util.Scanner;

public class RemoveString {

    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String: ");
        String str=sc.next();

        System.out.println("Answer : "+skip(str));

    }

    static String skip(String up){

        if(up.isEmpty()){

            return "";
        }



        if(up.startsWith("others")){
            return skip(up.substring(6));
        }else {
            return up.charAt(0) + skip(up.substring(1));
        }

    }}
