package Binary_Search;
//search elements in rotated sorted array with duplicate elements.
// Return true if the elements is found else return false

public class B6 {
    static int searchdupli(int[] a, int target){
        int n = a.length;
        int st = 0, end = n-1;
        while(st <= end){
            int mid = st + (end - st)/2;
            if(a[mid] == target){
                return mid;
            }
            else if(a[st] == a[mid] && a[end] == a[mid]){
                st++;
                end--;
            }
            else if(a[mid] <= a[end] ){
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
        int[] arr = {1,1,1,1,1,2,2,3,1};
        int target = 1;
        System.out.println(searchdupli(arr,target));
    }
}
