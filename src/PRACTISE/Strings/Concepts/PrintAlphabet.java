package PRACTISE.Strings.Concepts;

public class PrintAlphabet {
    static void main(String[] args) {
        String alphabets="";

        for (int i = 0; i <26 ; i++) {
            char ch =(char)('a'+i);
            alphabets+= ch+" ";
        }
        System.out.println(alphabets);
    }
}
