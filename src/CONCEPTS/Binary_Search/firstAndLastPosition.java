package JAVA.Binary_Search;

public class firstAndLastPosition {
    public static void main() {

        int[] arr= {1,2,3,3,9,9}; // array must be sorted
        int target=3;

        int[] result=searchRange(arr,target);
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

    }
    public static int[] searchRange(int[] nums, int target) {

        int first = -1,last=-1;
        int low = 0 ;
        int high = nums.length-1;

        while(low<=high){

            int mid =low + (high-low)/2;
            if(nums[mid]==target){
                first=mid;
                last=mid;

                while(first>0 && nums[first-1]==target){
                    first--;
                }
                while(last<nums.length-1 && nums[last +1]==target){
                    last ++;
                }
                break;
            }
            else if ( nums[mid ]> target){
                high = mid -1;
            }
            else{
                low= mid +1;
            }

        }
        return new int[]{first,last};


    }
}
