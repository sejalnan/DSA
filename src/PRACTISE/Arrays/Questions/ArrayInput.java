package CONCEPTS.Arrays.Questions;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayInput {

    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of Array: ");
        int size=sc.nextInt();


        String[] strings=new String[size];

        int[] arr = new int[size];

        System.out.print("Enter the elements :");
        //Taking input
        for(int i =0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            
        }

        //printing output-way1
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" ");

        }
        System.out.println();

        //printing output-way2
        for(int i : arr){
            System.out.print(i+ " ");
        }
        System.out.println();

        //printing output-way2
        System.out.print(Arrays.toString(arr));

        System.out.println();

        //Example 2
        System.out.println("Enter the Names: ");

        for (int i = 0; i < strings.length; i++) {

            strings[i]=sc.next();
        }

        System.out.print(Arrays.toString(strings));
    }
}
