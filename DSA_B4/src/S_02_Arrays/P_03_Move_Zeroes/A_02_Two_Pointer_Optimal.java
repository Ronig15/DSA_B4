package S_02_Arrays.P_03_Move_Zeroes;

import java.util.Scanner;

public class A_02_Two_Pointer_Optimal {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array :");
        int n = sc.nextInt();
        System.out.print("Fill the Array with "+n+" Integers : ");
        int[] nums = new int[n];
        for( int i =0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        moveZeroes(nums);
        System.out.print("After moving all Zero to end The Array looks like: ");
        for( int i =0;i<n;i++){
            System.out.print(nums[i]+" ");
        }
        sc.close();
    }
    private static void moveZeroes(int[] nums){
        int n = nums.length;
        int j = 0;
        int i = 0;
        for( i=0 ;i<n;i++){
            if(nums[i] == 0)break;
        }
        for(j = i+1;j<n;j++){
            if(nums[j] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
    }
}
