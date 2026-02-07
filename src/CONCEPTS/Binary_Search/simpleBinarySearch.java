package JAVA.Binary_Search;

public class simpleBinarySearch {
    public static void main() {
        int[] arr= {1,2,3,5,9};
        int target=5;
        System.out.println("Hey User, ");
        int result=searchIndex(arr,target);
        System.out.println("Element Found At Index: "+result);

    }
    public static int searchIndex(int[] arr,int target){

       int low = 0 ;
       int high = arr.length-1;

       while(low<=high){

           int mid =low + (high-low)/2;
               if(arr[mid]==target){return mid;}
               else if ( arr[mid ]> target){
                   high = mid -1;
               }
               else{
                   low= mid +1;
               }

           }

       return -1;
    }
}
