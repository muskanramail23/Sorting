package Sorting;

public class Radix_sort {
    static int findmax(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i< arr.length;i++ ){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    static void countSort(int[] arr,int place){
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        for(int i = 0; i< arr.length;i++){
            count[(arr[i]/place)%10]++;
        }
        //prefix sum of count array
        for (int i = 1; i < count.length ; i++) {
            count[i] +=count[i-1];
        }
        //find the index of each element in original array and put it in output array
        for (int i = n-1; i >=0; i--) {
            int idx = count[(arr[i]/place)%10] - 1;
            output[idx] = arr[i];
            count[(arr[i]/place)%10]--;
        }
        //copy all elements of output to array
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
    static void radix(int[] arr){
        int max = findmax(arr);
        //apply counting sort
        for (int place = 1; max/place > 0 ; place *= 10) {
            countSort(arr,place);
        }
    }
    public static void main(String[] args) {
        int[] arr = {170,45,75,90,802,2};
        radix(arr);
        for(int val :arr){
            System.out.print(val + " ");
        }
    }
}
