package PRACTISE.OOPS.oop7;
import java.util.*;

public class Collections {
    static void main(String[] args) {

        //Collection is Interface which is implemented by List,Set,Queue.


        //List is the parent of ArrayList and LinkedList.

        List<Integer>  list1 =new ArrayList<>();
        List<Integer>  list2=new LinkedList<>();

        list1.add(2);
        list1.add(7);
        list1.add(9);
        list1.add(3);
        System.out.println("ArrayList: "+list1);

        list2.add(9);
        list2.add(3);
        list2.add(2);
        list2.add(7);

        System.out.println("LinkedList: "+list2);


    }
}
