package Binary_Search;
// find the occurrence of a given element x, given that the array is sorted. if no occurrence found return -1.
public class B1 {
    static int firstOccurrence(int[] arr, int target){
        int st = 0 ,end = arr.length-1;
        int fo = -1;
        while(st < end){
            int mid = (st + (end- st)/2);

            if(target == arr[mid]){
                fo = mid;
                end = mid -1;
            }
            else if(target < arr[mid]){
                end = mid -1;
            }
            else{
                st = mid +1;
            }
        }
        return fo;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,2,5,5,5,5,5,6,6,6};
        int target = 5;
        System.out.println(firstOccurrence(arr,target));
    }
}

