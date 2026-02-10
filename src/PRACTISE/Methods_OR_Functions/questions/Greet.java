package PRACTISE.Methods_OR_Functions.questions;

import java.util.Scanner;

public class Greet {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter the Greetings: ");
        String msg=sc.nextLine();
        System.out.println(greet(msg));
    }
    static String greet(String greet){
        return greet;
    }
}