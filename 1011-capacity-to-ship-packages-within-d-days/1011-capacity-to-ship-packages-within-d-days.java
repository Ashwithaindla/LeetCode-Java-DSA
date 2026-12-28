class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int low = 0;
        int high = 0;
        for(int i = 0 ; i < n;i++){
          low = Math.max(low, weights[i]);
           high += weights[i];
        }
         int ans = high;
           while (low <= high) {

            int mid = low + (high - low) / 2;

            if (possible(weights, mid, days)) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
    static boolean possible(int[] weights,int capacity, int days){

        int count = 1;
        int load = 0;
  for (int i = 0; i < weights.length; i++) {
    if(load + weights[i] > capacity){
          count++;
          load = weights[i];
    }
    else{
        load  += weights[i];
    }
  }
  return count <= days;
    }
    }