package JAVA.Patterns;

import java.util.Scanner;

//    *****
//    *****
//    *****
//    *****
//    *****
public class p2 {

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();



        for(int i =0;i<n;i++ ){
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
