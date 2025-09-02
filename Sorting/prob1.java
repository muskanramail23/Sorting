package Sorting;
// given an array where all its elements are sorted in increasing order except two swapped elements,
// sort it in a linear time. Assume there are no duplicate in the array
// input [3,8,6,7,5,9,10]
//output [3,5,6,7,8,9,10]
public class prob1 {
    static void display(int[] arr){
        for(int val : arr){
            System.out.print(val + " ");
        }
    }
    static void sortArray(int[] arr){
        int x = -1, y = -1;
        int n = arr.length;
        if(n <= 1) return;
        for (int i = 1; i < n; i++) {
            if(arr[i-1] > arr[i]){
                if(x == -1){
                    x = i -1;
                    y = i;
                }
                else{
                    y = i;
                }
            }
        }
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {10,3,6,7,8,1};
        sortArray(arr);
        display(arr);
    }
}
