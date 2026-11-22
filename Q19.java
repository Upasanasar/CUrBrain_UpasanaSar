import java.util.Scanner;

public class Q19 {
    public static void rev(int arr[], int start , int end )
    {
        int temp;
        for( int i = start ; i < (start + end + 1)/2 ; i++)
        {
            temp = arr[i];
            arr[ i] = arr[start + end -i];
            arr[start + end - i] = temp;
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
        System.out.println("Enter the k:");
        int k = sc.nextInt();
        k = k % n;
        rev(arr , 0 , n-1);
        rev(arr, 0, k-1);
        rev(arr, k , n-1);
        for(int i = 0; i < n; i++)
        {
        System.out.print(" " + arr[i]);
        }
         System.out.println();
    }
}

