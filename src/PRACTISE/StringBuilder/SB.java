package CONCEPTS.StringBuilder;

//  It is used to resolve the cons of String Class :- Which in String Builder
// the variables are mutable .

public class SB {
    static void main(String[] args) {
        StringBuilder alphabetBuilder=new StringBuilder();


           for(int i = 0; i <26 ; i++){
                char ch = (char) ('a' + i);
                alphabetBuilder.append(ch);
            }
            System.out.println(alphabetBuilder.toString());

            System.out.println( alphabetBuilder.append("sejal"));

            System.out.println(alphabetBuilder.deleteCharAt(3));

    }
}
