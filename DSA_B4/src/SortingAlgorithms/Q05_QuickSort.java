package SortingAlgorithms;
import java.util.Scanner;
public class Q05_QuickSort {
    static void main() {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Fill the Array With "+n+" Integers : ");
        for (int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        arr = QuickSort(arr, 0 ,n-1);
        System.out.print("After Sorting We Get :");
        for (int i =0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    public static int[] QuickSort(int[] arr , int left,int right){
        if(left <right) {
            int pivotIndex = partition(arr, left, right);
            QuickSort(arr, left, pivotIndex);
            QuickSort(arr, pivotIndex + 1, right);
        }
        return arr;
    }
    public static int partition(int [] arr, int left, int right){
        int i = left;
        int j = right;

        int pivot = arr[0];
        while( i< j){
            while(arr[i] <= pivot){
                i++;
            }
            while (arr[j]>pivot){
                j--;
            }
            if(arr[i]<arr[j]){
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i]= temp;
            }
        }
        int temp = arr[j];
        arr[j] = arr[left];
        arr[left]  = temp;
        return j;
    }
}
