package JAVA.Arrays;

import java.util.Scanner;

public class FibonacciSeries {


    public static void main(){
        System.out.print("enter number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fib(n);
    }

    public static void fib(int n ){
        int prev=0;
        int curr=1;

        for(int i =0; i<n; i++){
            System.out.println(prev + " ");
            int next = prev + curr;
            prev=curr;
            curr=next;


        }

    }

}
