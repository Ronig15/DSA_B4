package S_02_Arrays.P_01_Missing_in_Array_GFG;

import java.util.Scanner;

public class Optimal_Using_Formula {
    /*

    https://www.geeksforgeeks.org/problems/missing-number-in-array1416/1

    Problem Statement :-
        You are given an array arr[] of size n - 1 that contains distinct integers in the range from 1 to n (inclusive).
        This array represents a permutation of the integers from 1 to n with one element missing.
        Your task is to identify and return the missing element.

        Examples:
        Input: arr[] = [1, 2, 3, 5]
        Output: 4
        Explanation: All the numbers from 1 to 5 are present except 4.

    Approach :-
        Since the array contains all numbers from 1 to n except one Number, I first calculate the expected sum of numbers
        from 1 to n using the mathematical formula: Expected Sum = n × (n + 1) / 2
        Then I calculate the actual sum of all elements present in the array.
        The difference between the expected sum and the actual sum gives the missing number.
        Missing Number = Expected Sum − Actual Sum
        This approach avoids sorting or using any extra data structure, making it both simple and efficient.

    Time Complexity :- O(n);
    Space Complexity :- O(1);

    */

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
