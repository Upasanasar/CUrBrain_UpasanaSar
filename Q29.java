import java.util.*;
public class Q29{
    public static boolean validate(String s , String t){
    int ti = 0, si = 0 ;
    while(si < s.length() && ti < t.length()){
        if(Character.toUpperCase(s.charAt(si)) == (Character.toUpperCase(t.charAt(ti)))){
            ti++;
        }
        si++ ;
    }
    if(ti == t.length())
        return true;
    else
        return false;
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the stream : ");
        String s = sc.nextLine();
        System.out.println("Enter the target : ");
        String t = sc.nextLine(); 
        System.out.println(validate(s , t));
        sc.close();
    }
}