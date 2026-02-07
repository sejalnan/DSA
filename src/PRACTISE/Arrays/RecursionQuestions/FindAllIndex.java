package CONCEPTS.Arrays.RecursionQuestions;

import java.util.ArrayList;

public class FindAllIndex {
    static void main(String[] args) {
        int[] arr={1,5,2,3,5,6,7};
        int target=5;
        ArrayList<Integer> list=new ArrayList<>();
        System.out.println("Position of elements :  "+find1(arr,target,0,list));
        System.out.println("Position of elements :  "+find2(arr,target,0));
    }
    // Way 1
     static ArrayList find1(int[] arr, int target, int index,ArrayList<Integer> list){
        if(index== arr.length) return list;

        if(arr[index]==target) list.add(index);

        return find1(arr,target,index+1,list);

     }
    // Way 2
    static ArrayList find2(int[] arr, int target, int index){
        ArrayList<Integer> list=new ArrayList<>();

        if(index== arr.length) return list;

        if(arr[index]==target) list.add(index);


        ArrayList<Integer> ans=find2(arr,target,index+1);

        list.addAll(ans);

        return list;

    }
}
