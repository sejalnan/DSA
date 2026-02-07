package Linear_Search;

public class linearSearch {

    public static void main(String[] args) {

        int[] a={1,2,3,4,5,6,90,22,42,2};
        int t=220;
        boolean res=linearSearch(a,t);
        if(res==true){
            System.out.println("Target:"+t);
            System.out.println("Element is  Found" );
        }
        else{
            System.out.println("Target:"+t);
            System.out.println("Sorry!!! Element does not found");
        }


    }

    static boolean linearSearch(int[] arr,int target){

        if(arr.length==0){
            return false;
        }

        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]==target )
            {
                return true;
            }

        }


        return false;
    }

}