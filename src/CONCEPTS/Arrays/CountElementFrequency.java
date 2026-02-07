package JAVA.Arrays;

import java.util.HashMap;

public class CountElementFrequency {
    static int element_count = 0;
    static int maxfreq = 0;

    public static void main() {
        int[] nums = {1, 2, 3, 2, 1, 4};
        HashMap<Integer, Integer> ansMap = new HashMap<>();

        // 1->2,2->2 ,3->1,4->1

        for (int i : nums) {
            int freq = ansMap.getOrDefault(i, 0);
            ansMap.put(i, freq + 1);

        }
        System.out.print("MaxFrequency: ");

        for (int value : ansMap.values()) {
            if (value > 0 && value > maxfreq) {
                maxfreq = value;
            }
        }
        System.out.println(maxfreq);


        System.out.print("Elements having maxFrequency: ");
        for (int key : ansMap.keySet()) {
            int value = ansMap.get(key);

            if (value == maxfreq) {

                element_count += 1;
            }
        }
        System.out.print(element_count);

        System.out.println();
        int result = element_count * maxfreq;
        System.out.println( "Final Output: " +result);

    }
}