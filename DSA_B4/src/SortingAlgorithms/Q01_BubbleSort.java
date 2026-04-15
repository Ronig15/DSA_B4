package SortingAlgorithms;
import java.util.Scanner;
public class Q01_BubbleSort {
    public static int[] bubbleSort(int arr[] , int n){
        for(int i = 0;i<n-1;i++){
            boolean didSwap = false;
            for(int j = 0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = true;
                }
            }
            if(!didSwap ){
                break;
            }
        }
       return arr;
    }
    static void main() {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Fill the Array With "+n+" Integers : ");
        for (int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        arr = bubbleSort(arr, n);
        System.out.println("After Sorting We Get :");
        for (int i =0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
