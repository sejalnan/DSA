package CONCEPTS.Arrays.RecursionQuestions;

public class BinarySearch {
   public static void main() {

       int[] arr={1,2,3,5,6,7};
       int target=9;
       System.out.println("Index of Target Variable is :  "+search(arr,target,0,arr.length-1));

    }
    static int search(int[] arr , int target,int start,int end){

       if(start>end)return -1;

       int mid= start + (end-start)/2;

       if(arr[mid]==target) {
           return mid;
       }

       if(arr[mid]>target)  {return search(arr,target,start,mid-1);}

         return search(arr,target,mid+1,end);


   }}
