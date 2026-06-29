package SortingAlgorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q04_MergeSort {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Fill the Array With "+n+" Integers : ");
        for (int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        mergeSort(arr, 0, n-1);
        System.out.print("After Sorting We Get :");
        for (int i =0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }

    public static void merge(int[] arr, int low, int mid, int high) {
        List<Integer> temp = new ArrayList<>();
        int left = low, right = mid + 1;

        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right])
                temp.add(arr[left++]);
            else
                temp.add(arr[right++]);
        }
        while (left <= mid) {
            temp.add(arr[left++]);
        }
        while (right <= high){
            temp.add(arr[right++]);
        }
        for (int i = low; i <= high; i++) {
            arr[i] = temp.get(i - low);
        }
    }

    public static void mergeSort(int[] arr, int low, int high) {
        if (low >= high) return;
        int mid = (low + high) / 2;
        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);
        merge(arr, low, mid, high);
    }
}

