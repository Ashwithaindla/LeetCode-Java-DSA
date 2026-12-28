class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;
        int sum = 0;
        int low = 1;
        int high = 0;
        for(int i = 0 ;i < nums.length ;i++){
              high = Math.max(high, nums[i]);
        }
int ans = high;
while (low <= high) {
       int mid = low + (high - low) / 2;

            if (possible(nums, mid, threshold)) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
  }
  return ans;
}
static boolean possible(int[] nums,int divisor,int threshold){
         long sum = 0;
           for (int i = 0; i < nums.length; i++) {
            sum += (long)Math.ceil((double)nums[i] / divisor);
}
return sum <= threshold;
}
} 