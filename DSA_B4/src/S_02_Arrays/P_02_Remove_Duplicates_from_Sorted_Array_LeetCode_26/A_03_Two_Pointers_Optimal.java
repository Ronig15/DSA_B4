package S_02_Arrays.P_02_Remove_Duplicates_from_Sorted_Array_LeetCode_26;

import java.util.ArrayList;
import java.util.Scanner;

public class A_03_Two_Pointers_Optimal {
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

    Approach (Two Pointer):-
        Since the array is already sorted, all duplicate elements are placed next to each other.
        I use the two-pointer technique to remove duplicates in-place without using any extra space.
            - The first pointer (i) keeps track of the index of the last unique element.
            - The second pointer (j) traverses the array from left to right.
        For every element:
            - If nums[j] is different from nums[i], it means we have found a new unique element.
            - I increment i and copy nums[j] to nums[i].
        After the traversal, the first (i + 1) elements of the array contain all the unique
        elements in their original sorted order.
        Finally, I return (i + 1), which represents the number of unique elements.
        This approach satisfies all the problem requirements:
            - Modifies the array in-place
            - Preserves the relative order of elements
            - Uses constant extra space

    Time Complexity: O(n)
    Space Complexity: O(1)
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
        if(nums.length == 0){
            return 0;
        }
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
