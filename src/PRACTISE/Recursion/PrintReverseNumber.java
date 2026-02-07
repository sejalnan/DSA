void main() {
    print(5);

}
public static void print(int n){
    if(n==1){
        System.out.println(n); // end of function
        return;
    }
    System.out.println(n);
    print(--n); // priint(n-1)

}