package S_02_Arrays.P_02_Remove_Duplicates_from_Sorted_Array_LeetCode_26;

import java.util.ArrayList;
import java.util.Scanner;

public class A_01_ArrayList {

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
