package PRACTISE.Patterns;

public class diamondPattern {
    public static void main(String[] args) {

        pattern28(5);
        pattern3(5);


    }
    static void pattern28(int n){
        System.out.println("Pattern 6: ");
        for (int r = 0; r < 2*n ;r++) {
            int cols= r > n ? 2*n-r : r;
            int spaces= n-cols;
            for (int s = 0; s < spaces; s++) {
                System.out.print(" ");

            }
            for (int j = 0; j <cols; j++) {
                System.out.print("* ");

            }
            System.out.println();

        }

    }
    static void pattern3(int n)
    {
        System.out.println("Pattern: ");
        for (int i = 1; i <= n; i++)
        {
            int spaces=n-i;
            for (int s = 0; s < spaces; s++) {
                System.out.print("  ");}

            for (int j = i; j >= 1; j--) {
                System.out.print(j+" ");

            }
            for (int j = 2; j <= i; j++) {
                System.out.print(j+" ");

            }
            System.out.println();

        }

    }
}
