import java.util.*;
public class Q32 {
    public static int isvowel(char ch){
        if( ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' )
            return 1 ;
        else
            return 0 ;
    }
    public static int count(String s , int k ){
        int curr_count , max_count = 0 ;
        int n = s.length();
        for(int i = 0 ; i < k ; i++){
                max_count += isvowel(s.charAt(i));
            }
        curr_count = max_count;
        for(int i = k ; i < n ; i++){
            curr_count = curr_count - isvowel(s.charAt(i - k)) + isvowel(s.charAt(i));
            if (curr_count > max_count )
                max_count = curr_count;
            }
        return max_count;
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string :");
        String s = sc.next();
        System.out.println("Enter the value of k:");
        int k = sc.nextInt();
        System.out.println(count(s , k )) ;
        sc.close();
    }   
}