class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
         for (int n = 0; n < numRows; n++) {

            List<Integer> row = new ArrayList<>();
           long ans = 1;
            row.add(1);
        for(int i = 0; i< n;i++){
            ans = ans *(n-i);
           ans = ans / (i + 1);
           row.add((int)ans);

        }
       result.add(row);
    }
    return result;
}
}