package PRACTISE.OOPS.oop7;

public class Enums {



    enum Week implements Hello{


        Monday,Tuesday,Wednesday,Thursday,Friday,Sunday;


        //this is not public or protected,only private or default

        //Internally: public static final Week Monday = new Week();
        Week(){
            System.out.println(this);
        }

        @Override
        public void print() {
            System.out.println("This is print method");
        }
    }
    //these are enum constant
    // public ,static ,final
    //type is week



   public static void main(String[] args){
        Week week;

        week=Week.Sunday;


        for(Week i:week.values()){
            System.out.print(i + " ");
        }

        week.print();

        System.out.println(week.ordinal());

       System.out.println(Week.valueOf("Sunday"));

    }

}
