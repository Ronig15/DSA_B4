package S_02_Arrays.P_03_Move_Zeroes;

import java.util.Scanner;

public class A_01_Loops {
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
        int[] temp = new int[n];
        int k = 0;
        for( int i = 0;i<n;i++){
            if( nums[i] > 0){
                temp[k++] = nums[i];
            }
        }
        while(k<n){
            temp[k] = 0;
            k++;
        }
        for( int j =0;j<n;j++){
            nums[j] = temp[j];
        }
    }

}
