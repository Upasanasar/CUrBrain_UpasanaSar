import java.util.*;
public class Q34 {
    public static int atmost(int arr[] , int n , int limit ){
        if (limit < 0)
            return 0 ;
        int total = 0 , odd = 0 , left = 0 ;
        for(int i = 0; i < n; i++){
            if(arr[i] % 2 != 0)
                odd++ ;
            while(odd > limit){
                if(arr[left] %2 != 0)
                    odd-- ;
            left++ ;
            }
            total += i - left + 1 ; 
        }
        return total ;
    }
    public static int exact(int arr[] , int n , int k){
        return atmost(arr,n , k) - atmost(arr , n , k-1) ;
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the value of k:");
        int k = sc.nextInt();
        System.out.println("Enter the elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }
       System.out.println(exact(arr , n ,  k )) ;
       sc.close();
    }
}
