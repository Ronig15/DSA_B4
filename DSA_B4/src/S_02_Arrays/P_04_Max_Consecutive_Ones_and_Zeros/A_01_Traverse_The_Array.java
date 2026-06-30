package S_02_Arrays.P_04_Max_Consecutive_Ones_and_Zeros;

import java.util.Scanner;

public class A_01_Traverse_The_Array {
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
        int max1 = 0, max0 = 0, count1 =0, count0 = 0;
        int n = arr.length;

        for( int i =0;i<n;i++){
            if( arr[i] == 1){
                count0 = 0;
                count1++;
                max1 = Math.max( max1, count1);
            }else{
                count1=0;
                count0++;
                max0 = Math.max(max0, count0);
            }
        }
        return Math.max(max1, max0);
    }

}
