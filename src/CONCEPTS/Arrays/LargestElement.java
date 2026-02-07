package JAVA.Arrays;

import java.util.Scanner;

//Brute Force one can be

public class LargestElement {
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

        System.out.println("Largest Element: "+largest(arr));
    }

    public static int largest(int[] arr){
        int l=arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>l){
                l=arr[i];
            }

        }
        return  l ;

    }
}
