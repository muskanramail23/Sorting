package Binary_Search;
// find peak and return its index
// if multiple peeks are present return any one
public class findpeakElement {
    static int findpeak(int[] a){
        int n = a.length;
        int st = 0 , end = n-1;
        while(st <= end){
            int mid = st + (end-st)/2;
            if(mid == 0 || a[mid] > a[mid-1] && mid == n-1 || a[mid] > a[mid+1]){
               return mid;
            }
            else if(a[mid] < a[mid+1]){
                st = mid +1;
            }
            else{
                end = mid -1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] a= {1,2,1,3,5,6,4};
        System.out.println(findpeak(a));
    }
}
