package JAVA.Patterns;

public class p1 {

    static void main() {
        //         *
        //        * *
        //       *   *
        //      *     *
        //     *********

        int n = 5;


        for (int i = 1; i < n; i++) {

            for (int j = i; j < n; j++) {
                System.out.print(" ");
                for (int k = 1; k < 2 * j - 1; k++) {

                    if (k == 1 || i == 6 || k == (2 * i - 1)) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println("");

            }


        }


    }
}


