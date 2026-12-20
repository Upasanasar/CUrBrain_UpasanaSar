import java.util.*;
public class Q28{
    public static boolean path(String p)
    {
        int start = 0 ,end = p.length() - 1;
        while(start < end){
            while (!Character.isLetter(p.charAt(start))){
                start++ ;
            }
            while (!Character.isLetter(p.charAt(end))){
                end-- ;
            }
            if((Character.toUpperCase(p.charAt(start))) != (Character.toUpperCase(p.charAt(end))))
                return false;
            start++ ;
            end-- ;
        }
        return true;
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the drone path : ");
        String p = sc.nextLine();
        System.out.println(path(p));
        sc.close();
    }
}