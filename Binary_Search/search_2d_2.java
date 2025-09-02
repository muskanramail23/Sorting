package Binary_Search;
// same as previous one the only difference is it is sorted column wise also
public class search_2d_2 {
    static boolean search(int[][] arr, int target){
        int n = arr.length;
        int m = arr[0].length;
        int i = 0, j = m-1;
        while(i <n && j >=0){
            if(arr[i][j] == target) return true;
            if(target < arr[i][j]){
                j--;
            }
            else{
                i++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[][] = {{2,4,6,8},{5,6,7,20},{7,11,13,25},{12,14,17,30}};
        int target = 14;
        System.out.println(search(arr,target));
    }
}
