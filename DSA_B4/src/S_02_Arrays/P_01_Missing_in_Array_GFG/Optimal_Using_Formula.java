package S_02_Arrays.P_01_Missing_in_Array_GFG;

import java.util.Scanner;

public class Optimal_Using_Formula {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array :");
        int n = sc.nextInt();
        System.out.print("Fill the Array with "+n+"Integers : ");
        int[] nums = new int[n];
        for( int i =0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        int ans = missingNum(nums);
        System.out.println("The missing number in the Array is : "+ans);
        sc.close();
    }
    public static int missingNum(int nums[]) {
        long n = nums.length +1;
        long sum =0;
        for(int i =0;i<nums.length;i++){
            sum += nums[i];
        }
        long expSum = n*(n+1)/2;
        return (int)(expSum -sum);
    }
}
