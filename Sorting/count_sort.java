package Sorting;

public class count_sort {
    static int findmax(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i< arr.length;i++ ){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    static void basicCountSort(int[] arr){
       // find the largest element
       int max = findmax(arr);
       int[] count = new int[max+1];
       for(int i = 0; i< arr.length;i++){
           count[arr[i]]++;
       }
       int k =0 ;
        for (int j = 0; j < count.length; j++) {
            for (int i = 0; i < count[j] ; i++) {
                arr[k++] = j;
            }
        }
    }
    static void display(int[] arr){
//int n = arr.length;
        for(int val : arr){
            System.out.print(val + " ");
        }
    }
    static void countSort(int[] arr){
        int n = arr.length;
        int[] output = new int[n];
        int max = findmax(arr);
        int[] count = new int[max+1];
        for(int i = 0; i< arr.length;i++){
            count[arr[i]]++;
        }
        //prefix sum of count array
        for (int i = 1; i < count.length ; i++) {
            count[i] +=count[i-1];
        }
        //find the index of each element in original array and put it in output array
        for (int i = n-1; i >=0; i--) {
            int idx = count[arr[i]] - 1;
            output[idx] = arr[i];
            count[arr[i]]--;
        }
        //copy all elements of output to array
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,4,5,2,2,5};
        display(arr);
        System.out.println();
       // basicCountSort(arr);
        countSort(arr);
        display(arr);
    }
}
