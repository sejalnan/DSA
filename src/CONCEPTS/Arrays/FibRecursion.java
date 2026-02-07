package JAVA.Arrays;

import java.util.Scanner;

public class FibRecursion {
        public static void main() {
            System.out.print("enter number: ");
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            fib(n);
        }

    public static int fibAnswer(int n) {
      if(n<=1){
          return  n ;
      }
      else{
         return  fibAnswer(n-1)+fibAnswer(n-2);
      }

    }
        public static int fib(int n) {
           return fibAnswer(n);
        }
    }