package JAVA.Arrays;

import java.util.Arrays;
import java.util.Scanner;
public class FibArray
{
    public static void main(String[] args) {
        System.out.print("enter number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fib(n);
    }
    public static int fibAns(int n,int[] arr) {
        if(n<=1 || arr[n]!=0){
            return  arr[n] ;

        }
        else {
            int fibNo = fibAns(n - 1, arr) + fibAns(n - 2, arr);
            arr[n] = fibNo;
            System.out.print(fibNo + " ");
            return fibNo;

        }

    }
    public static int fib(int n) {
        int[] arr = new int[n+1];

        Arrays.fill(arr,0);
        if(n>1){
            arr[1]=1;
            System.out.print(arr[1]+" ");

        }else{
            return n ;
        }
        return fibAns(n,arr);
    }
}





