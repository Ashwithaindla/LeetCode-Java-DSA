class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
       HashSet<Integer> set = new HashSet<>();
         int longest = 0;
         for(int i = 0 ;i < n;i++){
            set.add(nums[i]);
         }
         for(int num : set){
         if(num == Integer.MIN_VALUE || !set.contains(num-1)){
            int x = num;
            int count =  1;
            while( x < Integer.MAX_VALUE  && set.contains(x+1)){
                x++;
                    count++;
            }
            longest = Math.max(longest, count);
         }
         }
         return longest;
    }
}