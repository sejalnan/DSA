package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class BasicsOfQueue {
    static void main(String[] args) {
        Queue<Integer> queue=new LinkedList<>();

        //Adding Elements
        queue.add(2);
        queue.add(7);
        queue.add(9);
        queue.add(1);
        queue.add(6);
        queue.add(0);

        System.out.println(queue);
        System.out.println("Size of Queue: "+queue.size());

        System.out.println(queue.remove());
        System.out.println(queue.remove());

        System.out.println("Size of Queue: "+queue.size());

        System.out.println(queue.offer(2));
        System.out.println(queue.offer(8));


    }
}
