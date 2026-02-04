
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a Number Please: ");
    int number=sc.nextInt();

    System.out.println("Fibonacci Number is : "+ fib(number));

}

public static int fib(int n ){

    if(n<=1){
        return n;// base condition
    }
    else{
    int res =fib(n-1)+fib(n-2);

    return res;
}}
