package S_02_Arrays.P_04_Max_Consecutive_Ones_and_Zeros;

import java.util.Scanner;

public class A_02_Traverse_The_Array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array :");
        int n = sc.nextInt();
        System.out.print("Fill the Array with "+n+" Integers : ");
        int[] nums = new int[n];
        for( int i =0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        int ans = maxConsecBits(nums);
        System.out.println("The maximum number of consecutive 1’s/0's in the array is: "+ans);
        sc.close();
    }
    private static int maxConsecBits(int[] arr) {
        // code here
        int count= 1;
        int maxCount = 1;
        for(int i = 1; i < arr.length ; i++){
            if(arr[i] == arr[i-1]){
                count++;
                maxCount = Math.max(maxCount , count);
            }
            else{
                count = 1;
            }
        }
        return maxCount;
    }
}
