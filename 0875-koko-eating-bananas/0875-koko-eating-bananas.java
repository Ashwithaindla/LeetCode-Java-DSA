class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for(int i = 0 ; i < piles.length ;i++){
            high = Math.max(high,piles[i]);
        }
        int ans = high;
           while (low <= high) {

            int mid = low + (high - low) / 2;
          
             long totalhours = calculateHours(piles, mid);

            if(totalhours <=  h){
                ans = mid;
                high = mid - 1; 
            }
            else{
                low = mid + 1;
            }
           }
              return ans;
    }
     static long calculateHours(int[] piles, int speed) {
        long hours = 0;
           for (int i = 0; i < piles.length; i++) {
              hours += (piles[i] + speed - 1L) / speed;

           }
           return hours;
}
}