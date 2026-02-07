package JAVA.Linked_List;

import java.util.LinkedList;

public class Internal_LL {
    static void main() {
        LinkedList<Integer> linkedList=new LinkedList<>();
        linkedList.add(3);
        linkedList.addFirst(5);
        linkedList.add(1,3);
        linkedList.addLast(9);


        System.out.println("LinkedList :"+linkedList);
        System.out.println("Checking Index of First Element :"+linkedList.indexOf(6));
        System.out.println("Element:"+linkedList.element());
        System.out.println("IsContainElement :"+linkedList.contains(6));
        System.out.println(linkedList.reversed());



    }

}
