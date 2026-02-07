package Arrays;

import java.lang.reflect.GenericDeclaration;
import java.util.Arrays;

public class ReverseElements {

        static void main(String[] args) {
            int[] arr={1,2,4,5,9,8,7};
            System.out.println(Arrays.toString(arr));
           int[] rev= reverseElement(arr);
            System.out.println(Arrays.toString(rev));





        }
        static int[] reverseElement( int[] arr)
        {
            int start=0;
            int end=arr.length-1;
            while(start< end)
            {
                swap(arr, start,end);
                start++;
                end--;
            }
            return arr;
        }
        static void swap(int[] arr ,int index1,int index2){
            int temp=arr[index1];
            arr[index2]=arr[index1];
            arr[index1]=temp;
        }
    }


