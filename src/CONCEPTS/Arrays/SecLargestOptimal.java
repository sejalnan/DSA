package JAVA.Arrays;

import java.util.Scanner;

public class SecLargestOptimal {

    private static final int INT_MAX =999999 ;

    public static void main() {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the Size of Array: " );
        int n = sc.nextInt();
        System.out.println();
        System.out.print("Enter the Elements of Array: " );
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("Second Largest Element : "+secLargest(arr));

    }

    public  static int secLargest(int[] arr){
        int largest=arr[0];
        int secLargest=-1;
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>largest){
                secLargest=largest;
                largest=arr[i];

            }
        }
        return secLargest;
    }




}
