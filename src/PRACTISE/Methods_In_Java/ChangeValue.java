package PRACTISE.Methods_In_Java;

public class ChangeValue {
    public void main(String[] args) {
         int[] a={1,2,3,4,9,8,7};
         changeValue(a);
        System.out.println(a[4]);


    }

    private void changeValue(int[] arr) {
        arr[4]=54;
    }
}
