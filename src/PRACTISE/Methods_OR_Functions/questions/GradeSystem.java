/*  QUESTION

Write a program that will ask the user to enter his/her marks (out of 100).
Define a method that will display grades according to the marks entered as below:

Marks        Grade
91-100         AA
81-90          AB
71-80          BB
61-70          BC
51-60          CD
41-50          DD
<=40          Fail

 */


package Methods_OR_Functions;
import java.util.Scanner;

public class GradeSystem {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Marks: ");
        int marks=sc.nextInt();

        if(checkMarks(marks)==false){
            return;
        }
        else{
            String Grade=grade(marks);
            System.out.println(Grade);
        }


    }
    static boolean checkMarks(int m){
        if ( m >100  || m<0) {
            System.out.println("Please Enter Valid Marks");
            return false;
        }else return true;
    }

     static String grade(int m){
        if(m>=91 && m<=100)
        {
            return "Grade: AA";
        }
        else if (m>=81 && m<=90)
        {
            return "Grade: AB";

        }else if (m>=71 && m<=80)
        {
            return "Grade: BB";
        }else if (m>=61 && m<=70)
        {
            return "Grade: BC";

        }else if (m>=51 && m<=60)
        {
            return "Grade: CD";

        }else if (m>=41 && m<=50)
        {
            return "Grade: DD";

        }else
            return "YOU ARE FAIL";

    }
}
