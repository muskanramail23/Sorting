package Binary_Search;
// peek index or mountain
// 1 4 1 0
// output = 1
// peek index is what at which the elements are decreasing
public class peek_index {
    static int peekIndex(int[] a){
        int st = 0 , end = a.length-1;
        int ans = -1;
        while (st <= end){
            int mid = st +(end-st)/2;
            if( a[mid]<a[mid+1]){
                ans = mid +1;
                st = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] a = {1,2,3,4,3,2,1};
        System.out.println(peekIndex(a));
    }
}