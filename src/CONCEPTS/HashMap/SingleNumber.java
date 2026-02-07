package JAVA.HashMap;
import java.util.HashMap;
//  PROBLEM: 136
public class SingleNumber {
    static void main(String[] args)
    {
        int  result =singleNumber(new int[]{1,4,1,2,4});
        System.out.println(result);

    }

    public static int singleNumber(int[] nums) {
        int res = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            hm.put(i, hm.getOrDefault(i, 0) + 1);
        }

        for (int k : hm.keySet()) {
            if (hm.get(k) == 1) {
                res=k;
            }


        }

        return res;
    }


}