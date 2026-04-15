package SortingAlgorithms;

import java.util.Scanner;

public class Q02_SelectionSort {
    static void main() {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Fill the Array With "+n+" Integers : ");
        for (int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        arr = selectionSort(arr, n);
        System.out.println("After Sorting We Get :");
        for (int i =0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    public static int[] selectionSort(int[] arr, int n) {
        for(int i = 0;i<n;i++){
            int mini = i;
            for(int j = i+1 ;j<n;j++){
                if(arr[mini] >arr[j]){
                    mini = j;
                }
            }
            int temp = arr[mini];
            arr[mini] = arr[i];
            arr[i] = temp;
        }
        return arr;
    }
}
