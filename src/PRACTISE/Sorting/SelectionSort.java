package CONCEPTS.Sorting;

import java.util.Arrays;
import java.util.Scanner;

//Find the max element and swapped with the last index Or correct index
//Find min element and swapped with the first index

public class SelectionSort {

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of Array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.print("Enter the elements :");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Array Elements : ");
        System.out.print(Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            int lastIndex= arr.length-1;
            int maxValue=getMaxValue(arr,0,lastIndex);
        }


    }
    static int getMaxValue(int[] arr,int start,int end){
        int max=start;
        for (int i = start; i < end; i++) {
            if(arr[i]>arr[max]){

            }
        }
        return max;
    }
}
//Time Complexity:  Worst Case: O(n)^2 , Best Case: O(n)

//Space Complexity: O(1)