class Solution {
    public String replaceDigits(String s) {
        char[] carr = s.toCharArray();
        for(int i=1;i<s.length();i+=2){;
            carr[i] = shift(s.charAt(i-1),(int)(s.charAt(i))-'0');
        }
        return new String(carr);
    }
    private char shift(char c, int val){
        return (char) (c+val);
    }
}