package PRACTISE.Basics;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner input=new Scanner(System.in);

        //Reading String
        System.out.println("Enter Name: ");
        String name= input.nextLine();
        System.out.println("Hey!! your name is "+name);

        //Reading Integer
        System.out.println("Enter Age: ");
        int age= input.nextInt();
        System.out.println("Your age is "+age);

        //Reading float
        System.out.println("Enter Salary: ");
        float salary= input.nextFloat();
        System.out.println("Salary is "+salary);


        System.out.println("Enter Status: ");
        boolean status=input.nextBoolean();
        System.out.println("Current Status is :"+status);


    }

}

