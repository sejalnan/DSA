package CONCEPTS.ArrayList;

import java.util.ArrayList;

public class Basics {
    static void main() {
        ArrayList<Integer> arrayList=new ArrayList<>();

        arrayList.add(3);
        arrayList.addFirst(4);
        arrayList.add(4);
        arrayList.add(6);
        arrayList.addFirst(43);
        arrayList.add(9);
        arrayList.addLast(34);

        System.out.println(arrayList);
        }


}
