package Arrays;

public class MaxElement {

    static void main(String[] args) {
        int[] arr={1,2,4,5,9,8,7};
        System.out.println("Max Element: "+maxElement(arr,0, arr.length));


    }
    static int maxElement( int[] arr ,int start,int end)
    {
        int max=arr[0];
        for (int i = start; i < end; i++) {
            if(max<arr[i]){
                max=arr[i];
            }

        }
        return max;
    }
}
