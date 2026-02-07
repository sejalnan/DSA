package ConditionalStatements;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three elements :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int max = a;

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }
        System.out.print(" Max Element :"+max);


        //OR
        int m=Math.max(c,Math.max(a,b));
        System.out.println("Max Element :" +m);

    }


}