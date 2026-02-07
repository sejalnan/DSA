package CONCEPTS.Arrays.Questions;

import java.util.Scanner;

public class Array2D {

    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of Array: ");
        int size=sc.nextInt();


        int [][] arr2d=new int[size][size];
        System.out.print("Enter the Elements: ");
        for (int i = 0; i < arr2d.length; i++) {
            for (int j = 0; j <arr2d[i].length ; j++) {
                arr2d[i][j]=sc.nextInt();

            }

        }
        System.out.println("Print the Elements");
        for (int i = 0; i < arr2d.length; i++) {
            for (int j = 0; j <arr2d[i].length ; j++) {
                System.out.print(arr2d[i][j]+" ");

            }
            System.out.println();

        }



        }

    }
