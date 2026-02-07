package Arrays;

public class SwapElements {
    static void main(String[] args) {

        int[] arr={1,2,4,5,9,8,7};


        //Before swapping
        System.out.println("Before Swapping");
        for(int i:arr){
            System.out.print(i+" ");
        }
        swap(arr,1,4);
        //After swapping
        System.out.println();
        System.out.println("After Swapping");
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
    static void swap(int[] arr ,int index1,int index2){
        int temp=arr[index1];
        arr[index2]=arr[index1];
        arr[index1]=temp;
    }
}
