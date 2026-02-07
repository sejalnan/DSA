package CONCEPTS.Sorting;
import java.util.Arrays;
import java.util.Scanner;

//Bubble Sort Or Sinking Sort Or Exchange Sort

public class BubbleSort {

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


        //Sorting Logic

        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length-i; j++) {
                int temp ;
                    if( arr[j-1]>arr[j]){
                        temp  = arr[j-1];
                        arr[j-1]= arr[j];
                        arr[j]= temp;
                    }
            }
        }

        System.out.println();
        System.out.print("Sorted Array using Bubble Sort: ");
        System.out.print(Arrays.toString(arr));

    }
}

//Time Complexity: O(n)^2

//Space Complexity: O(1)