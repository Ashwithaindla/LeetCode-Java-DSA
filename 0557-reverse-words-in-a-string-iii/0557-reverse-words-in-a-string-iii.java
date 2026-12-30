class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        int start = 0;
        for(int i = 0 ; i <= n ;i++){
            if(i == n || arr[i] == ' '){
               int left = start;
               int right = i-1;
            while(left < right){
                char temp =  arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            start = i + 1;
        }
        }
     return new String(arr);
    }
}