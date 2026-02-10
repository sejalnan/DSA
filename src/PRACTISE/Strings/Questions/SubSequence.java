package PRACTISE.Strings.Questions;



    //Subsets-> May or May not be adjacent element Collection in same order
    //[2,3,4]->[2],[3],[4],[2,3],[2,4],[3,4],[2,3,4]


import java.util.ArrayList;
import java.util.Scanner;

public class SubSequence {



        public static void main() {
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter String: ");
            String str=sc.next();

            System.out.print("Subsets: ");
            subSeq("",str);
            subSequence("",str);

        }

        static void subSeq(String p,String up){

            if(up.isEmpty()){
                System.out.print(p +" ");
                return ;
            }

            char ch =up.charAt(0);

            subSeq(p+ch,up.substring(1));
            subSeq(p,up.substring(1));

        }

        static ArrayList<String> subSequence(String p, String up){

            if(up.isEmpty()){
                ArrayList<String> list =new ArrayList<>();
                list.add(p);
                return  list;

            }

            char ch =up.charAt(0);

            ArrayList<String> l= subSequence(p+ch,up.substring(1));
            ArrayList<String> r= subSequence(p,up.substring(1));

             l.addAll(r);

             return l;
        }


}
