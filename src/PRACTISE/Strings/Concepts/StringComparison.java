package PRACTISE.Strings.Concepts;

public class StringComparison
{
    static void main(String[] args) {

        String a="sejal";
        String b ="sejal";

        System.out.println(a==b); // It checks the reference as well as value

        //How to create te diff object of same value

        String c =new String("value1");
        String d =new String("value1");

        System.out.println(c==d);

        // Method in String

        System.out.println(c.equals(d));

        System.out.println(c.charAt(0));

        System.out.println(c.length());

        System.out.println(a.toLowerCase());

        System.out.println(a.toUpperCase());

        System.out.println(c.concat(a));

        System.out.println(a.compareToIgnoreCase(c));

        System.out.println(a.endsWith("al"));


    }
}
