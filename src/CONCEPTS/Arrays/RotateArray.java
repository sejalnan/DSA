package JAVA.Arrays;

public class RotateArray {

    public static void main() {

        int[]  nums = {1,2,3,4,5,6,7};
        int k = 3;
        for (int i = 0; i < (nums.length); i++) {
            System.out.print(nums[i] + " ");

        }

        rotate(nums,k);
        System.out.println();
        for (int i = 0; i < (nums.length); i++) {
            System.out.print(nums[i] + " ");
        }
    }

       public static void rotate(int[] nums, int k) {

           int n= nums.length;

           k = k%n;
           for(int j = 0 ; j<k;j++) {
               int curr = nums[n - 1];

               for (int i = n - 2; i >= 0; i--) {

                   nums[i+1] = nums[i];

               }
               nums[0]=curr;


           }



       }
}



