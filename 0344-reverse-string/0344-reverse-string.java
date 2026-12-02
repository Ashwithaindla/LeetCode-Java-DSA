class Solution {
    public void reverseString(char[] s) {
    reverse(s,0,s.length-1);
}
  static void reverse(char[] s, int r,int e) {
    if(r >= e){
        return;
    }
    char temp = s[r];
    s[r] = s[e];
    s[e] = temp;
    reverse(s,r+1,e-1);
  }
}