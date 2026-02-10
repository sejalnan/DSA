package PRACTISE.OOPS.oop7;

import java.util.*;

public class Vector {
    static void main() {

        //Vector also implements the List
        //In Vector only one thread allowed to work with vector until it get finished with it.
        //But in Arraylist multiple thread can access the Arraylist, Hence it is preferred

        List<Integer> vector=   new java.util.Vector();
        vector.add(23);
        vector.add(228);
        vector.add(89);
        vector.add(31);
        System.out.println(vector);
    }
}
