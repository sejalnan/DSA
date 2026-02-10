package PRACTISE.Strings.Questions;

import java.util.Scanner;

// remove app only if it's not apple

public class RemoveSomething {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String: ");
        String str=sc.next();

        System.out.println("Answer : "+skipAppNotApple(str));

    }

    static String skipAppNotApple(String up){

        if(up.isEmpty()){

            return "";
        }

        if (up.startsWith("app") && !up.startsWith("apple")){
            return skipAppNotApple(up.substring(3));
        }else {
            return up.charAt(0) + skipAppNotApple(up.substring(1));
        }

    }
}
