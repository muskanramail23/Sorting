package Binary_Search;
// find the square root of the given non-negative value x. Round it off to the nearest floor integer value.
// input = 4
// output = 2
public class B3 {
    static int squareRoot(int x){
        int st = 0, end = x;
        int ans = -1;
        while(st <= end){
            int mid = st + (end - st)/2;
            int val = mid*mid;
            if( val == mid){
                return mid;
            }
            else if( val > x){
                end = mid -1;
            }
            else{
                st = mid +1;
                ans = mid;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int x = 24;
        System.out.println(squareRoot(x));
    }
}
