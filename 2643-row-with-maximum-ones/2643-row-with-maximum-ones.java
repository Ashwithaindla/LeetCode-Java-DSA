class Solution {
 public int lowerBound(int[] arr, int n) {
        int low = 0;
        int high = n-1;
        int ans = n;
        while(low <= high){
            int mid = low +(high -low) / 2;
               if (arr[mid] == 1) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
        public int[] rowAndMaximumOnes(int[][] mat) {
              int m = mat.length;
        int n = mat[0].length;

    int countmax = 0;
    int index = 0;
    for(int i = 0; i< mat.length;i++){
         Arrays.sort(mat[i]);
    int count = n - lowerBound(mat[i], n);
       if (count > countmax) {
                countmax = count;
                index = i;
            }
        }

         return new int[]{index, countmax};
    }
}