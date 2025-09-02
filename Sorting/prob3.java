package Sorting;
//sort array containing only 0,1 and 2
// [0 2 1 2 0 0]
// [0 0 0 1 2 2]
public class prob3 {
    static void display(int[] arr){
        for(int val : arr){
            System.out.print(val + " ");
        }
    }
    static void swap (int[] arr, int x,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    static void count012(int[] arr){
        int n = arr.length;
        int low = 0 , mid = 0 , high = n-1;
        while(mid <= high){
            if(arr[mid] == 0){
                swap(arr,low,mid);
                low++;
                mid++;
            }
            else if(arr[mid] == 1){
                mid++;
            }
            else {
                swap(arr,mid,high);
                high--;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr ={0,2,1,2,0,0};
        int n = arr.length;
        display(arr);
        count012(arr);
        System.out.println();
        display(arr);
    }
}
