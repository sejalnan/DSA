

public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a Number Please: ");
    int number=sc.nextInt();

    System.out.println("Factorial of given Number is : "+ fact(number));

}

public static int fact(int n){

    if(n==1){
        return 1;
    }
    return  n * fact(n-1);
}