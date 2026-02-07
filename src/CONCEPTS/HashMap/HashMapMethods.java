package JAVA.HashMap;

import java.sql.Struct;
import java.util.Arrays;
import java.util.HashMap;

public class HashMapMethods {
    static void main(String[] args)

            //Given a statement : print the duplicate words
            //Input: "Java is easy and java is powerful"
    {
        HashMap<String,Integer> hm=new HashMap<>();

        String str= "Java is easy , Java is platform independent and Java is powerful";
        System.out.println("[" +str+ "]");
        String[] words = str.split(" ");
        System.out.println("Number of words: "+words.length);

        //method 1

//        for(String w:words)
//        {
//            hm.put(w, hm.getOrDefault(w,0)+1);
//        }
//        System.out.println(hm);

        //method 2
        String duplicateKeys = "";
        for (String word:words ){

            if(hm.get(word)==null){
                hm.put(word,1);
            }
            else{
                int count=hm.get(word);
                if(count==1) duplicateKeys+=" "+word;
                hm.put(word,count+1);

            }
        } System.out.println(hm);



    }
}
