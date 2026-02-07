package CONCEPTS.Arrays.RecursionQuestions;

public class SearchElement {
    static void main(String[] args) {
        int[] arr={1,2,3,5,6,7};
        int target=9;
        System.out.println("Element is Found :  "+searchElement(arr,target,0));

    }
    public static boolean searchElement(int[] arr,int target,int index){
        if(index== arr.length) return false;

        if(arr[index]==target)return true;

        return searchElement(arr,target,index+1);
    }

}
