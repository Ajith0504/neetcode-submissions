class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int l = 0, r = n-1;
        
        while(l < r){
            while(l < r && !alphaNum(s.charAt(l))){
                l++;
            }
            while(r > l && !alphaNum(s.charAt(r))){
                r--;
            }
            if(Character.toLowerCase(s.charAt(l)) !=
                Character.toLowerCase(s.charAt(r))){
                    return false;
            }
                l++;
                r--;
        }
        return true;
    }

    public boolean alphaNum(char c){
        return (c >= '0' && c <= '9' ||
                c >= 'a' && c <= 'z' ||
                c >= 'A' && c <= 'Z'
        );
    }
}
