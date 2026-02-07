package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class BasicsOfArrayList {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        ArrayList<Integer> list=new ArrayList<>(5);
        //adding elements
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(25);
        list.add(80);
        list.add(7);
        System.out.println(list);

        //checking element present or not
        System.out.println(list.contains(5));

        //changing value of element
        list.set(0,5);
        System.out.println(list);

        //remove elemet
        int s=list.size()-1;
        list.remove(s);
        System.out.println(list);

        //temporary reverse
        System.out.println(list.reversed());
        System.out.println(list);




    }
}
