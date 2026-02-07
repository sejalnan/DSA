package CONCEPTS.Sorting;
import java.util.Arrays;
import java.util.Scanner;

//For Every Index element put that element on the correct index of LHS.


 public class InsertionSort
 {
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
    }

    //find the smallerst element and 

}
