package JAVA.Date_Handling;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Basics {
    static void main() {
        Date newDate=new Date();
        System.out.println(newDate);

        //converting Date to LocalDate

        LocalDate convertedDate=newDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        //converting Date to LocalDateTime

        LocalDateTime convertedDate2=newDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();


        //Creating Local Date
        LocalDate localDate=LocalDate.now();
        System.out.println("LocalDate:"+localDate);

        LocalDateTime localDateTime=LocalDateTime.now();
        System.out.println("LocalDateTime:"+localDateTime);

        //LocalDate to Data Conversion

      LocalDate  d= java.sql.Date.valueOf(localDate).toLocalDate();
        System.out.println("LocalDate to Date:"+d);



        //Date formatting
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy : HH:mm:ss");
        DateTimeFormatter formatter1=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println(formatter.format(localDateTime));
        System.out.println(formatter1.format(localDateTime));

        //Methods

        LocalDate date1 =LocalDate.parse("2005-04-02"); // It converts the string into Date
        System.out.println(date1);

        LocalDate output=date1.withDayOfYear(100);
        System.out.println("100 Days Later of the given Year: "+output);

        System.out.println(date1.getEra());

        System.out.println(date1.getMonth());

        System.out.println(date1.getYear());

        System.out.println(date1.isLeapYear());

        System.out.println(date1.lengthOfMonth());

        System.out.println(date1.lengthOfYear());

        // Used to compare ->IsAfter Function

        //Comparing 2 Dates
        System.out.println(date1.compareTo(output));
        System.out.println(output.compareTo(date1));
        System.out.println(output.compareTo(output));
        System.out.println(output.compareTo(localDate));
        System.out.println(localDate.compareTo(output));

    }
}
