package S_02_Arrays.P_02_Remove_Duplicates_from_Sorted_Array_LeetCode_26;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class A_01_ArrayList {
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
        I used an ArrayList to store only unique elements from the given array.
        For each element in the input array, I check whether it already exists in the list.If it is not present,
        I add it to the list. Since ArrayList does not enforce uniqueness by itself, I manually ensure that only
        distinct elements are inserted. Finally, I copy the unique elements back into the original array and return
        the size of the list, which represents the number of unique elements. This approach works as a brute-force
        solution for removing duplicates.

        However, it does NOT fully satisfy the optimal constraints of the problem because:
            - It uses extra space (ArrayList), so it is not in-place
            - It performs a nested search, making it inefficient for large inputs
            - It does not utilize the fact that the input array is sorted

        Therefore, this is a valid brute-force conceptual approach,
        but NOT the optimal solution for LeetCode 26.

    Time Complexity: O(n^2)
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
        ArrayList<Integer> list = new ArrayList<>();
        for( int i =0;i<n;i++){
            boolean flag = false;
            for( int j = 0;j<list.size();j++){
                if(nums[i]== list.get(j)){
                    flag = true;
                    break;
                }
            }
            if(flag == false){
                list.add(nums[i]);
            }
        }
        for( int i =0;i<list.size();i++){
            nums[i] = list.get(i);
        }
        return list.size();

    }
}
