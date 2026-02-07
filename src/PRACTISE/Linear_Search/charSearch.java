package Linear_Search;

public class charSearch {
public static void  main(String[] args) {

    String name="SejalNandanwar";
    char target='m';
    boolean r=charSearch(name,target);
    if(r==true) System.out.println("Character is Present");
    else System.out.println("Character is not Present");

}
    public static  boolean charSearch(String name,char t){
    if(name.length()==0){
        return false;
    }
        for (int i = 0; i < name.length(); i++) {
            if(t==name.charAt(i)){
                return true;
            }
        }
        return false;

        }
}