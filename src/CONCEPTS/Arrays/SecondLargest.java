package JAVA.Arrays;

import java.util.Scanner;

public class SecondLargest {

        public static void main() {
            Scanner sc =new Scanner(System.in);
            System.out.print("Enter the Size of Array: " );
            int n = sc.nextInt();
            System.out.println();
            System.out.print("Enter the Elements of Array: " );
            int[] arr=new int[n];
            for (int i = 0; i < n; i++) {
                arr[i]=sc.nextInt();
            }

            System.out.println("Second Largest Element: "+seclargest(arr));
        }

        public static int seclargest(int[] arr){
            int n =arr.length;
            int l=arr[n-1];
            for (int i =n-2;i>=0;i--) {
                if(arr[i]!=l){
                    int secLargest=arr[i];
                    break;
                }
                else{
                    return -1;

                }

            }
            return  l ;

        }
    }


