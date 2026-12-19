import java.util.*;
public class Q26{
    public static void segregate(int n , int arr[])
    {
        int even = 0 , temp;
        for(int i = 0; i < n; i++){
            if(arr[i] % 2 == 0){
                temp = arr[even];
                arr[even] = arr[i];
                arr[i] = temp;
                even++ ;

            }
        }
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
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
        segregate(n , arr);
    }
}
