package JAVA.Patterns;

//    1
//    1 2
//    1 2 3
//    1 2 3 4
//    1 2 3 4 5

import java.util.Scanner;

public class p3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();

        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
            
        }
    }
}
