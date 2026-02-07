

public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a Number Please: ");
    int number=sc.nextInt();
    System.out.println("Product Of Digits Of Given Number is  : "+ digitProduct(number));
}

public static int digitProduct(int number)
{

    if(number%10  ==  number){ return number;}

    return number%10 * digitProduct(number/10);
}
