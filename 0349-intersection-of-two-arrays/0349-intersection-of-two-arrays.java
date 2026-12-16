class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int m = nums1.length;
        int n = nums2.length;
        int i = 0;
        int j = 0;
        ArrayList<Integer> list = new ArrayList<>();
        while(i < m &&  j < n){
            if(nums1[i] < nums2[j]){
                 i++;
            }
            else if (nums1[i] > nums2[j]){
                j++;
            }
            else{
               if(list.size() == 0 || list.get(list.size()-1) != nums1[i]){
                 list.add(nums1[i]);
               }
               i++;
                j++;
            }
        }
    int[] ans = new int[list.size()];

        for (int k = 0; k < list.size(); k++) {
            ans[k] = list.get(k);
        }

        return ans;
    }
}