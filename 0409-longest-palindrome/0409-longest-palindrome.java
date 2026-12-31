class Solution {
    public int longestPalindrome(String s) {
     int[] hash  = new int[128];
     for(int i = 0 ; i < s.length();i++){
        hash[s.charAt(i)]++;
     }   
     int count = 0;
     boolean odd = false;
     for(int i = 0 ; i < 128 ; i++){
        if(hash[i] % 2 == 0){
            count += hash[i];
        }
        else{
            count += hash[i] - 1;
            odd = true;
        }
     }
      if(odd){
            count++;
        }

        return count;
    } 
}