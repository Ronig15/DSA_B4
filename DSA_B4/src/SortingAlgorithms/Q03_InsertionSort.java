package SortingAlgorithms;

import java.util.Scanner;

public class Q03_InsertionSort {
    static void main() {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Fill the Array With "+n+" Integers : ");
        for (int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
//        arr = insertionSort(arr, n);
        // we can return or not does not matter because array passed as an object;
        insertionSort(arr, n);
        System.out.print("After Sorting We Get :");
        for (int i =0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    private static void insertionSort(int[] arr, int n) {
        for(int i = 1;i<n;i++) {
            int temp = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > temp) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }
    }
}
