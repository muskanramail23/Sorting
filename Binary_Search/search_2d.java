package Binary_Search;

import java.util.Scanner;

// search the target in 2d matrix
// value are sorted as row wise only
public class search_2d {
    static boolean searchMatrix(int[][] arr, int target){
     int n = arr.length;
     int m = arr[0].length;
     int st = 0 , end = m*n-1;
     while( st <= end){
         int mid = st +(end - st)/2;
         int midElt = arr[mid/m][mid%m];
         if(midElt == target) return true;
         else if(target < midElt){
             end = mid -1;
         }
         else{
             st = mid +1;
         }
     }
     return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and columns :");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        System.out.println("Enter the elements");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the target value :");
        int x = sc.nextInt();
        System.out.println( searchMatrix(arr,x));
    }
}
