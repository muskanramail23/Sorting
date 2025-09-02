package Binary_Search;
// all elements are unique
// a rotated sorted array is a sorted array on which rotation operation has been preformed some number of times.
//given  a rotated sorted array , find the index of the minimum element in the array.
public class B4 {
    static int findMin(int[] a){
        int n = a.length;
       int st = 0,end = n-1;
       int ans = -1;
       while(st <=  end){
           int mid = st + (end - st)/2;
           if(a[mid] <= a[n-1]){
               ans = mid;
               end = mid -1;
           }
           else{
               st = mid +1;
           }
       }
       return  ans;
    }
    public static void main(String[] args) {
        int[] arr = {3,4,5,1,2};
        System.out.println(findMin(arr));

    }
}
