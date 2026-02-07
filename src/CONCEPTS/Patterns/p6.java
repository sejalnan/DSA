package JAVA.Patterns;

import java.util.Scanner;
// 1 2 3 4 5
// 1 2 3 4
// 1 2 3
// 1 2
// 1
public class p6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();

        for (int i = 1; i <=n; i++) {

            for (int j = 1; j <=n-i+1 ; j++) {
                System.out.print(j+" ");

            }
            System.out.println();


        }
    }
}

