package Binary_Search;

public class BSearch {
    // better formula = mid = (st + (end -st)/2)
    static boolean binaryByRecursion(int[] arr,int st, int end ,int target){
        if(st > end){
            return false;
        }
        int mid = (st + end)/2;
        if(target == arr[mid]){
            return true;
        }
        else if(target < arr[mid]){
            return binaryByRecursion(arr,st,mid-1,target);
        }
        else{
            return binaryByRecursion(arr,mid+1,end,target);
        }
    }
    static boolean binarysearch(int[] arr,int x){
        int n = arr.length;
        int st = 0;
        int end  = n-1;
        while(st <= end){
            int mid = (st + end) /2;
            if(x == arr[mid]){
                return true;
            }
            else if(x < arr[mid]){
                end = mid -1;
            }
            else{
                st = mid + 1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {2,3,5,6,7,8};
        int target = 6;
        System.out.println( binaryByRecursion(arr,0, arr.length-1,target));
//        int target = 0;
//        while (target != 10){
//            System.out.printf("%d is in arr : %b \n" ,target ,binarysearch(arr,target));
//            target++;
//        }
    }
}
