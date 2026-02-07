package JAVA.Patterns;

import java.util.Scanner;

public class p4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();

        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();

        }
    }
}
