package S_02_Arrays.P_02_Remove_Duplicates_from_Sorted_Array_LeetCode_26;

import java.util.Scanner;

public class A_03_Two_Pointers_Optimal {
        static void main() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the size of the Array :");
            int n = sc.nextInt();
            System.out.print("Fill the Array with "+n+" Integers : ");
            int[] nums = new int[n];
            for( int i =0;i<n;i++){
                nums[i] = sc.nextInt();
            }
            int ans = removeDuplicates(nums);
            System.out.println("The unique elements in the Array is : "+ans);
            sc.close();
        }
    private static int removeDuplicates(int[] nums){
        if(nums.length == 0)return 0;
        int i=0;
        for(int j=1; j<nums.length; j++){
            if(nums[i] != nums[j]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }
}
