import java.util.*;
public class Q33 {
    public static int count(String s , int max_errors ){
        int n = s.length();
        int curr_errors = 0 ;
        int left = 0 , right = 0 , best_len = 0 ;
        for (int i = 0 ; i < n; i++){

            if(s.charAt(right) == 'E')
                curr_errors ++;

            while( curr_errors >  max_errors ){
                if(s.charAt(left) == 'E')
                    curr_errors -- ;
                left++ ;
            }

            if((right + 1 - left) > best_len)
                best_len = right + 1 - left ;
            right ++ ;
        }
        return best_len;   
        }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string :");
        String s = sc.next();
        System.out.println("Enter the value of max errors :");
        int max = sc.nextInt();
        System.out.println(count(s , max )) ;
        sc.close();
    }   
}

