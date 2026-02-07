package Arrays;

public class ChangeArrayElements {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,2};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");

        }
        changeArrayElement(arr);
        System.out.println();
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");

        }
    }
    static void changeArrayElement(int[] arr){
        arr[0]=343;
    }

}
