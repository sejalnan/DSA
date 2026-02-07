//package JAVA.HashMap;
//
//import java.util.HashMap;
//
//public class jewels_and_stones {
//
//
//    public static void main() {
//
//
//    }
//        public int numJewelsInStones(String jewels, String stones) {
//
//
//                    HashMap<Character,Integer> hm = new HashMap<>();
//                    int count=0;
//
//                    for(int i=0;i<jewels.length();i++){
//
//                        hm.put(jewels.charAt(i),getOrDefault(jewels.charAt(i),0)+1);
//                    }
//
//                    for(int j=0;j<stones.length();j++)
//                    {
//                        char s=stones.charAt[j];
//                        if(hm.containsKey(s))
//                        {
//                            count++;
//                        }
//                    }
//
//
//            return count;
//        }
//}
