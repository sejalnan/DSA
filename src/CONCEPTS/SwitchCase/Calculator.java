package SwitchCase;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number 1: ");
        int n1 = sc.nextInt();
        System.out.print("Enter Number 2: ");
        int n2 = sc.nextInt();
        System.out.println("--------------------CALCULATOR--------------------");
        System.out.println("1.Addition");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("5.Reminder");
        System.out.print("Enter Operator: ");
        int c=sc.nextInt();

        switch (c){
            case 1:
                System.out.println("Addition: "+(n1+n2));
                break;
            case 2:
                System.out.println("Substraction: "+(n1-n2));
                break;
            case 3:
                System.out.println("Multiplication: "+(n1*n2));
                break;
            case 4:
                System.out.println("Division: "+(n1/n2));
                break;
            case 5:
                System.out.println("Remainder: "+(n1%n2));
                break;
            default:
                System.out.println("Please Enter Valid Operator..");
        }


    }
}