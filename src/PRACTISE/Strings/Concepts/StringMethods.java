package PRACTISE.Strings.Concepts;

import java.util.Arrays;

public class StringMethods {
    static void main(String[] args)
    {
        String value="Sejal Nandanwar";
        System.out.println(Arrays.toString(value.toCharArray()));
        System.out.println(value.toLowerCase());
        System.out.println(value.toUpperCase());
        System.out.println(value.indexOf('s'));
        System.out.println("        abc".strip());
        System.out.println(Arrays.toString(value.split(" ")));
        System.out.println(value.toCharArray());
        System.out.println(value.isBlank());
        System.out.println(value.isEmpty());
    }



}
