import java.util.*;
public class Q30{
    public static void square(int n , int arr[])
    {
        int start = 0 , end = n-1 ;
        int[] output = new int[n];
        for(int i = n-1 ; i > 0; i--)
        {
            if(Math.pow(arr[start],2) > Math.pow(arr[end],2)){
                output[i] = arr[start]*arr[start];
                start++;
            }
            else if(Math.pow(arr[start],2) < Math.pow(arr[end],2)){
                output[i] = arr[end]*arr[end];
                end-- ;
            }
            else{
                output[i] = arr[end]*arr[end];
                start++ ;
                end-- ;
            }
        }
        for(int i = 0; i < n; i++){
            System.out.print(output[i] + " ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }
        square(n , arr);
    }
}
