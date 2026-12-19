import java.util.*;
public class Q27{
    public static boolean budget(int n , int arr[],int target)
    {
        int cheap = 0 , pricey = n-1 ; 
        while(cheap < pricey)
        {
            if(arr[cheap]+arr[pricey] < target)
                cheap++ ;
            else if (arr[cheap]+arr[pricey] > target)
                pricey-- ;
            else 
                return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the prices:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target : ");
        int target = sc.nextInt();
        System.out.println(budget(n , arr , target));
    }
}
