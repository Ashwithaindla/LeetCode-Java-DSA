class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = lower_bond(nums,target);
            if(first == -1){
                 return new int[]{-1, -1};
            }
        int last = upper_bond(nums,target);
         return new int[]{first,last};
        }
    static int lower_bond(int[] nums,int target){
        int low =0;
        int high = nums.length -1;
        int first = -1;
        while(low <=  high){
              int mid = low + (high - low) / 2;

            if(nums[mid] == target){
                 first = mid;
                 high = mid -1;
            }
              else if (nums[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return first;
    }
    static int upper_bond(int[] nums,int target){
        
        int low = 0;
        int high = nums.length - 1;
        int last = -1;
        while(low <= high){
              int mid = low + (high - low) / 2;
        if(nums[mid] == target){
            last = mid;
            low = mid + 1;
        }
        else if(nums[mid] < target){
            low = mid +1;
        }
        else{
            high = mid -1;
        }
        }

               return last;
    }
        }