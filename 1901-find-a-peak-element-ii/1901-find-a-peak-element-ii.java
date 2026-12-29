class Solution {
    public int findpeak(int[][] mat,int n ,int col){
        int maxval = -1;
        int index = -1;
        for(int i =0;i<n;i++){
            if(mat[i][col] > maxval){
                maxval = mat[i][col];
                index = i;
            }
        }
           return index;
           
    }
    public int[] findPeakGrid(int[][] mat) {
 int n = mat.length;
 int m = mat[0].length;
 int low = 0;
 int high = m-1;
 while(low <= high){
    int mid = low +(high-low) / 2;
    int row = findpeak(mat,n,mid);
    int left = -1;
    int right = -1;
    if(mid > 0){
    left = mat[row][mid -1];
    }
    if(mid < m-1){
        right = mat[row][mid+1];
    }
    if(mat[row][mid] > left && mat[row][mid] > right){
        return new int[]{row,mid};
    }
    else if(mat[row][mid] < left){
                            high = mid - 1;

    }
    else{
        low = mid + 1;
    }

 }
    return new int[]{-1, -1};

    }
}