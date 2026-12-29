import java.util.*;
public class Q31 {
    public static float serverLoad(int arr[] , int n , int k , int max_sum){
        int curr_sum = max_sum ;
        for(int i = k ; i < n ; i++){
            curr_sum = curr_sum - arr[i - k] + arr[i];
            if (curr_sum > max_sum )
                max_sum = curr_sum;
        }
        float max_avg = max_sum /((float)k);
        return max_avg;
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the value of k:");
        int k = sc.nextInt();
        int max_sum = 0 ;
        System.out.println("Enter the elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
            if (i < k)
                max_sum += arr[i];
        }
       System.out.println(serverLoad(arr , n , k , max_sum)) ;
       sc.close();
    }   
}
