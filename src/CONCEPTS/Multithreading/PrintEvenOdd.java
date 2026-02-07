public static class PrintEvenOdd extends Thread {

    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();


   void printOdd(int num){

        if(num%2!=0)
            System.out.println(num);
    }

     void printEven(int num){

        if(num%2==0)
            System.out.println(num);
    }


}

public static void main(String[] args) {

    Thread t1=new PrintEvenOdd();
    


}