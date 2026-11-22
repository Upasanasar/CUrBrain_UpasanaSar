import java.util.*;
public class Q20
{
public static void runningSum(int arr[] , int n)
{
    int sum = 0 , curr ;
    for(int i = n-1 ;i >= 0 ; i --)
    {
        curr = arr[i];
        arr[i] = sum; 
        sum += curr;
    }
    System.out.print("The elements are : ");
    for(int i = 0; i < n; i++)
    {
        System.out.print(" " + arr[i]);
    }
    System.out.println();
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
        runningSum(arr , n);
    }
}
