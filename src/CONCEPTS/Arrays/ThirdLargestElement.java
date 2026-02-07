package JAVA.Arrays;

import java.util.Scanner;

public class ThirdLargestElement {
    static int secLargest = -1;
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of Array: ");
        int n = sc.nextInt();
        System.out.println();
        System.out.print("Enter the Elements of Array: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
       int sec=secLargest(arr);
        thirdLargest(arr,sec);
        System.out.println(thirdLargest(arr,sec));

    }

    public static int secLargest(int[] arr)
    {
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                secLargest = largest;
                largest = arr[i];

            }
        }
        return secLargest;


    }

    public static int thirdLargest(int[] arr , int secLargest)
    {
        int thirdLargest=-1;
        if(secLargest == -1){
            return -1;
        }
        for (int i = 0; i < arr.length; i++)
        {
            if(arr[i]<secLargest && thirdLargest<secLargest){
                thirdLargest=arr[i];
            }
        }
        return thirdLargest;
    }


}


