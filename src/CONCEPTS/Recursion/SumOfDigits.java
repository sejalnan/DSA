

public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a Number Please: ");
    int number=sc.nextInt();
    System.out.println("Sum Of Digits Of Given Number is  : "+ digitSum(number));
}

public static int digitSum(int number)
{

    if(number  ==  0){ return 0;}

    return number%10 + digitSum(number/10);
}

