package JAVA.Patterns;

import java.util.Scanner;
//    *****
//    ****
//    ***
//    **
//    *
public class p5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();

        for (int i = n; i >0; i--) {
            for (int j = i; j  > 0; j--) {

                System.out.print("*" );
            }
            System.out.println();

        }

    }
}