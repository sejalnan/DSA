/*
Step 1: no of line =no.of rows=no of times outer loop run
Step 2: For every row : 1) Find out the type of pattern and  2) column numbers
Step 3: What do you need to print
 */

package Patterns;
public class Main {
    static void main(String[] args) {
        pattern1(5);
        pattern2(5);
        pattern3(5);
        pattern4(5);
        pattern5(5);
        pattern6(5);

    }

    /*
         *****
         *****
         *****
         *****
         *****
     */
     static void pattern1(int n){
         System.out.println("Pattern 1: ");
         for (int i = 1; i < n; i++) {
             for (int j = 1; j <=n ; j++) {
                 System.out.print("*" +" ");

             }
             System.out.println();

         }
     }
    /*
         *
         **
         ***
         ****
         *****
     */

    static void pattern2(int n)
    {
        System.out.println("Pattern 2: ");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <=i ; j++) {
                System.out.print("*" +" ");

            }
            System.out.println();

        }

    }
    /*
         *****
         ****
         ***
         **
         *
     */
    static void pattern3(int n)
    {
        System.out.println("Pattern 3: ");
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <=n ; j++) {
                System.out.print("*" +" ");

            }
            System.out.println();

        }

    }
         /*
             1
             1 2
             1 2 3
             1 2 3 4
             1 2 3 4 5
         */
    static void pattern4(int n){
        System.out.println("Pattern 4: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <=i ; j++) {
                System.out.print(j+1 +" ");

            }
            System.out.println();

        }
    }
    /*
          1 1 1 1 1 1
          2 2 2 2 2
          3 3 3 3
          4 4 4
          5 5
          6
     */
    static void pattern5(int n){
        System.out.println("Pattern 5: ");
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <=n; j++) {
                System.out.print(j +" ");

            }
            System.out.println();

        }
    }
    /*
             *
             **
             ***
             ****
             *****
             ****
             ***
             **
             *
     */


    static void pattern6(int n){
        System.out.println("Pattern 6: ");
        for (int r = 0; r < 2*n ;r++) {
                int cols= r > n ? 2*n-r : r;
            for (int j = 0; j <cols; j++) {
                System.out.print("* ");

            }
            System.out.println();

        }
    }

}


