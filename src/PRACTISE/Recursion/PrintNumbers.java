
public static void main(String[] args) {
    print(1); //start of the function

}
public static void print(int n){
    if(n==10){
        System.out.println(n); // end of function
        return;
    }
    System.out.println(n);
    print(n+1);

}