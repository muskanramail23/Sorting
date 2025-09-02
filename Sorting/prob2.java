package Sorting;
//input [19,-20,7,-4,-13,11,-5,3]
//output [-20,-4,-13,-5,7,11,19,3]
public class prob2 {
    static void display(int[] arr){
        for(int val : arr){
            System.out.print(val + " ");
        }
    }
    static void sortBySign(int[] arr){
        int n = arr.length;
       int l = 0;
       int r = n-1;
       while(l <r){
           while(arr[l] < 0) l++;
           while(arr[r] > 0) r--;
           if(l <r){
               int temp = arr[l];
               arr[l] = arr[r];
               arr[r] =temp;
               l++;
               r--;
           }
       }
    }
    public static void main(String[] args) {
        int[] arr = {19,-20,7,-4,-13,11,-5,3};
        int n = arr.length;
        display(arr);
        sortBySign(arr);
        System.out.println();
        display(arr);
    }
}
