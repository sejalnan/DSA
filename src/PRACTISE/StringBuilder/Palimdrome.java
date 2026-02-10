package PRACTISE.StringBuilder;

public class Palimdrome {
    static void main() {
        
        String var="abchdcba";


        for (int i = 0; i < var.length()/2; i++) {
            char s=var.charAt(i);
            char e=var.charAt(var.length()-1);

            if(var==null || var.length()==0){
                System.out.println("You did not define the String");
                return;
            }
            if(s!=e){
                System.out.println("not palindrome")
                ;return;
            }
            else{
                System.out.println("palindrome");
                return;
            }
        }
    }
}
