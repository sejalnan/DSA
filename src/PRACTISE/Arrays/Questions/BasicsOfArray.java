package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class BasicsOfArray {

    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // Integer array declaration and initialization
        int[] arr=new int[5];

        //Taking inputs of array
        System.out.print("Please Enter the elements of Array: ");
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt(); }

        //Printing the elements
        System.out.print("Your Array Elements Are:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

        // String array declaration and initialization
        System.out.println();
        String[] st=new String[3];

        //taking inputs
        System.out.print("Please Enter the elements of Array: ");
        for (int i = 0; i < st.length ; i++) {
            st[i]=sc.nextLine();
        }

        //Printing elements
        System.out.print("Your Array Elements Are:");
        for (int i = 0; i < 3; i++) {
            System.out.print(st[i]+" ");

        }

        System.out.println(Arrays.toString(arr));




    }

}
