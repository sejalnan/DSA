package JAVA.HashMap;

import java.util.Scanner;

public class arrangeNumbers {
    public void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Enter the Size of Number: "+n);
        arrangeNumbers(n);

    }
        public int arrangeNumbers(int n)
        {

            long low=0,high=n;
            while(low<=high){
                long mid=low+(high-low)/2;
                long coins=mid*(mid*1)/2;

                if(coins<=n){
                    low=mid+1;
                }else{
                    high=mid-1;
                }

            }


            return n;
        }
}
