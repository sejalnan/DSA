package Linear_Search;

import java.util.Scanner;

public class minNum {
    public static void main(String[] args) {

        int[] a = {12, 2, 43, 40, 20, 3, 7};
        int ans=minValue(a);
        if(ans == -1){
            System.out.println("Element does not exist");
        }else System.out.println("Minimun Value Found: "+ans);


    }
    static int minValue(int[] arr){
        int min=arr[0];

        for ( int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];

                return min;

            }
        }return -1;
    }

}
