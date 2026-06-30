package S_02_Arrays.P_02_Remove_Duplicates_from_Sorted_Array_LeetCode_26;

import java.util.HashSet;
import java.util.Scanner;

public class A_02_HashSet {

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
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for( int i =0;i<n;i++){
            set.add(nums[i]);
        }
        int i = 0;
        for (int val : set) {
            nums[i++] = val;
        }
        return set.size();
    }
}
