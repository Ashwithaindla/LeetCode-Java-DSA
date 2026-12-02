class Solution {
    public boolean isPalindrome(String s) {
       return isPalindrome(s, 0, s.length() - 1);
    }
    static boolean isPalindrome(String s,int f,int l){
        if(f >=  l){
            return true;
        }
        if(!Character.isLetterOrDigit(s.charAt(f))){
                return isPalindrome(s, f + 1, l);
        }
        if(!Character.isLetterOrDigit(s.charAt(l))){
            return isPalindrome(s,f,l-1);
        }
        if(Character.toLowerCase(s.charAt(f)) != Character.toLowerCase(s.charAt(l))) {
            return false;
           
        }
        return isPalindrome(s,f+1,l-1);
    }
}