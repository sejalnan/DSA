package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Array_2D {
    static void main(String[] args) {
        int[][] arr1= new int[3][3]; //way-1

         int [][] arr2= new int[][]{{1, 2, 3}, {4, 5, 6}, {32, 54, 76}}; //way-2

        int[][] arr2D={{1,2,3,4},  // arrays inside a 2d array can have different size
                       {5,6},
                       {9,0,1,5}};


        //Taking inputs
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the elements of Array: ");

        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                arr1[i][j]=sc.nextInt();

            }

        }
        //printing output
        System.out.println();
        System.out.print("Elements of Array are: ");
        System.out.println();

        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                System.out.print(arr1[i][j] +" ");
            }
            System.out.println();

        }
        //toString
        System.out.println();
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(Arrays.toString(arr1[i]));
        }

        //for each
        System.out.println();
        for(int[] a:arr1){
            System.out.println(Arrays.toString(a));
        }


    }
}
