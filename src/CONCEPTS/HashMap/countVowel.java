package JAVA.HashMap;
import java.util.HashMap;

public class countVowel {
    static void main(String[] args) {
        {
            HashMap<Character, Integer> hm = new HashMap<>();

            String str = "Java is easy and powerful";
             int l=str.length();
             int vowelCount=0;
            System.out.println(str);
            str=str.toLowerCase();


            for( int i=0;i<l;i++)
            {
                char ch=str.charAt(i);
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                hm.put(ch, hm.getOrDefault(ch, 0)+1);

            }
            System.out.println(hm);
        }

    }}

