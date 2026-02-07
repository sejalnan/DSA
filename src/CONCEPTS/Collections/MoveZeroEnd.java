package JAVA.Collections;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Scanner;

public class MoveZeroEnd {
    static void main(String[] args) {

        //TAKING INPUTS
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size: ");
        int size=sc.nextInt();
        int[] arr=new int[size];

        System.out.print("Enter the Elements of Array: ");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println();

        int count=0;
        int times=0;

        //PRINTING ELEMENTS
        System.out.print("Array Elements: ");
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i] + " ");
            times++;
        }System.out.println();


        //LOGIC
        ArrayList<Integer> copy=new ArrayList<>();

        for(int i:arr)
        {
            if(arr[i]==0){
                count++;
                times++;
            }
            else {
                copy.add(i);
                times++;
            }

        }

        for(int i=0;i<count;i++){
            copy.add(0);
            times++;
        }
        System.out.println("Zero Moved: "+copy);

        System.out.println("Iteration Count: "+times);


    }
}
