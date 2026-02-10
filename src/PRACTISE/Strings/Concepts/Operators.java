package PRACTISE.Strings.Concepts;

import java.util.ArrayList;

public class Operators {

        // '+' is only work with primitives and if we are adding two different
        // non primitives then one of the opart me be string

    static void main(String[] args) {
        System.out.println('a'+'b');

        System.out.println("a"+"b");

        System.out.println('c'+9);

        System.out.println((char)('c'+9));

        System.out.println("ab"+new ArrayList<>());

        System.out.println(new Integer(32)+ " "  +new ArrayList<>() );

    }
}
