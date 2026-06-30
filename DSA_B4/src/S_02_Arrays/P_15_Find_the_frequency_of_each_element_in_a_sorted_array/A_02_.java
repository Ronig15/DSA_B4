package S_02_Arrays.P_15_Find_the_frequency_of_each_element_in_a_sorted_array;

public class A_02_ {
    static void main() {
        int arr[] = {1,1};
        int N = arr.length;
        printFreq(arr, N);
    }
    public static void printFreq(int [] arr, int n){
        int j = 0;
        int count =0;
        for( int i = 0;i<n;i++){
            boolean flag = true;
            if(arr[j] == arr[i]){
                count++;
            }else{
                System.out.println(arr[j] +" Frequency is : "+ count);
                count = 1;
                j = i;
                flag = false;
            }
        }
    }

}
