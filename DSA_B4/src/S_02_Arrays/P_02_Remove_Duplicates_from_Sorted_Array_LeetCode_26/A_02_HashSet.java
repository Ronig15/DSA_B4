package S_02_Arrays.P_02_Remove_Duplicates_from_Sorted_Array_LeetCode_26;

import java.util.HashSet;
import java.util.Scanner;

public class A_02_HashSet {
    /*
    https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/

    Problem Statement :-
        Given an integer array nums sorted in non-decreasing order, remove the duplicates
        in-place such that each unique element appears only once. The relative order of
        the elements should be kept the same.

        Consider the number of unique elements in nums to be k.
        After removing duplicates, return the number of unique elements k.
        The first k elements of nums should contain the unique numbers in sorted order.
        The remaining elements beyond index k - 1 can be ignored.

    Example 1:
        Input: nums = [1,1,2]
        Output: 2, nums = [1,2,_]
        Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2
        respectively. It does not matter what you leave beyond the returned k (hence they are underscores).

    NOTE:
        I used a Hashset to store each element from the array as a key.
        Since keys in a Hashset are unique, duplicates are automatically removed.
        Finally, I return the size of the HashSet, which represents the number of unique elements.

            This approach uses a HashSet to count unique elements.
            However, it does NOT satisfy the problem requirement of:
                - in-place modification of the array
                - maintaining elements within the same array structure
            Instead, it only computes the number of unique elements.
            Therefore, this is a valid brute-force conceptual approach,
            but NOT an optimal or accepted solution for LeetCode 26.

    Time Complexity: O(n)
    Space Complexity: O(n)

    */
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
