class Solution {
    public int countValidWords(String sentence) {
     String[] words = sentence.split(" ");
      int count = 0;
     for(int i = 0 ; i < words.length;i++){
           String word = words[i];
           if(word.length() == 0){
            continue;
           }
            if (isValid(word)) {
                count++;
            }
     }
        return count;
    }
       public boolean isValid(String word) {
          int n = word.length();
        int hyphen = 0;
        for (int i = 0; i < n; i++) {

            char ch = word.charAt(i);
            if(ch >= '0' && ch <= '9'){
                return false;
            }
            if(ch == '-'){
                hyphen++;
                 if (hyphen > 1 || i == 0 || i == n - 1) {
                    return false;
                }
               
                if (!Character.isLowerCase(word.charAt(i - 1))
                    || !Character.isLowerCase(word.charAt(i + 1))) {
                    return false;
                }
            }
                if( ch == '!' || ch =='.' || ch == ','){
                    if(i != n-1){
                          return false;
                    }
                }
            }
            return true;
        }
       }