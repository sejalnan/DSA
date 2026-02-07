package Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class BasicsOfDeque {
    public static void main() {
        Deque<Integer> deque=new ArrayDeque<>();
        deque.addFirst(6);
        deque.add(5);
        deque.addFirst(8);
        System.out.println(deque);
        deque.addFirst(8);
        System.out.println(deque);
        System.out.println(deque.removeFirst());
        System.out.println(deque);
    }
}
