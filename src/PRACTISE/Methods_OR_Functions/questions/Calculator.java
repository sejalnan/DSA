package Methods_OR_Functions;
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
        int choice=sc.nextInt();
        switch (choice){
            case 1:
                System.out.print("Addition"+add(n1,n2));
                break;
            case 2:
                System.out.print("Substraction"+sub(n1,n2));
                break;
            case 3:
                System.out.print("Multiplication :"+mul(n1,n2));
                break;
            case 4:
                System.out.print("Division :"+div(n1,n2));
                break;
            case 5:
                System.out.print("Remainder :"+rem(n1,n2));
                break;
        }


    }
    static int add(int a,int b){
        return a+b;
    }
    static int sub(int a,int b){
        return a-b;
    }
    static double mul(int a,int b){
        return a*b;
    }
    static double div(int a,int b){
        return a/b;
    }
    static double rem(int a,int b){
        return a%b;
    }

}