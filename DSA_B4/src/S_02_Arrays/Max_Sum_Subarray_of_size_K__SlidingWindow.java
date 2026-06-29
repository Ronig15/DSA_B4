package S_02_Arrays;

import java.util.Scanner;

public class Max_Sum_Subarray_of_size_K__SlidingWindow {
    public  static int maxSubarraySum(int[] arr, int k) {
        // Code here
        int sum = 0;
        int n = arr.length;
        int maxSum = 0;
        for( int i =0;i<k;i++){
            sum += arr[i];
        }
        maxSum =  Math.max(maxSum, sum);
        for( int i = k;i<n;i++){
            sum -= arr[i-k];
            sum += arr[i];
            maxSum =  Math.max(maxSum, sum);
        }
        return maxSum;
    }
    static void main() {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Fill the Array With "+n+" Integers : ");
        for (int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the Size of K : ");
        int k = sc.nextInt();
        int ans = maxSubarraySum(arr, k );
        System.out.println("The answer is : " + ans);

        sc.close();
    }
}
