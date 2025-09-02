package Binary_Search;
// all elements are unique
// given the rotated sorted array of integers, which contains distinct elements,
// and an integer target, return the index of target if it is in the array . otherwise return -1
public class B5 {
    static int search(int[] a,int target){
        int n = a.length;
        int st = 0, end = n-1;
        while(st <= end){
            int mid = st + (end - st)/2;
            if(a[mid] == target){
                return mid;
            }
            else if(a[mid] < a[end] ){
                if(target > a[mid] && target <= a[end]){
                    st = mid +1;
                }
                else{
                    end = mid -1;
                }
            }
            else{
                if(target >= a[st] && target < a[mid]){
                    end = mid -1;
                }
                else{
                    st = mid +1;
                }
            }
        }
        return  -1;
    }
    public static void main(String[] args) {
        int[] a = {9,10,11,12,1,2,3,4,5,6,7,8};
        int target = 12;
        System.out.println(search(a,target));
    }
}
