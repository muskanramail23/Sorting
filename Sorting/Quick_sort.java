package Sorting;

public class Quick_sort {
    static void display(int[] arr){
        for(int val : arr){
            System.out.print(val + " ");
        }
    }
    static void swap(int[] arr,int a , int b){
        int temp  = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
    static int partition(int[] arr, int st, int end){
        int pivot = arr[st];
        int count = 0;
        for (int i = st + 1; i <= end ; i++) {
            if(arr[i] <= pivot) count++;
        }
        int pivotIdx = st +count ;
        swap(arr,st,pivotIdx);
        int i = st , j = end;
        while( i < pivotIdx && j > pivotIdx){
            while (arr[i] <= pivot){
                i++;
            }
            while(arr[j] > pivot) j--;
            if(i < pivotIdx && j > pivotIdx){
                swap(arr,i,j);
                i++;
                j--;
            }
        }
        return pivotIdx;
    }

    static void quick(int[] arr,int st,int end){
       if(st >= end) return;
      int pi = partition(arr,st,end);
      quick(arr,st,pi-1);
      quick(arr,pi+1,end);
    }

    public static void main(String[] args) {
        int[] arr = {7,13,8,5,10,2,4};
        System.out.println("Before sorting : ");
        display(arr);
        int n = arr.length;
        System.out.println();
        quick(arr,0,n-1);
        System.out.println("After Sorting : ");
        display(arr);
    }
}
