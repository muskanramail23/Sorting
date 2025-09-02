package Sorting;

import java.util.Scanner;

public class Bubble_sort {
    static void bubble(int[] arr){
        int n = arr.length;
        boolean flag = false; //for suring that is there any swapping
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
              if(arr[j] >  arr[j+1]){
                  int temp = arr[j];
                  arr[j] = arr[j+1];
                  arr[j+1] = temp;
                  flag = true;
              }
            }
            if (flag == false) {
                return;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of array elements :");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for(int i = 0; i< n ;i++){
            arr[i] = sc.nextInt();
        }
        bubble(arr);
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
