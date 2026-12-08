class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        Set<Character> charS2 = new HashSet<>();
        for(char c : s2.toCharArray()) charS2.add(c);
        StringBuilder s1Filtered= new StringBuilder("");
        for(char c : s1.toCharArray()) if(charS2.contains(c)) s1Filtered.append(c);
        // s2 jitni baar aaya, usko n2 se divide krdege
        // System.out.println(s1Filtered.toString() + " " +s2);
        return func(s1Filtered.toString(),s2,0,n1)/n2;
        // abcd
        // cda
        // (n1/n2)*jitni baar s2 s1 me milra hai
    }
    private int func(String s1, String s2, int j, int rem){
        if(rem==0 || j>s2.length()) return 0;
        int count = 0;
        char[] a = s1.toCharArray(); 
        while(rem-- > 0){
            for(char c : a){
                if(c==s2.charAt(j)) j++;
                if(j==s2.length()){
                    count++; j=0;
                }
            }
        }
        //s2 jahan tk match hua wahan tk theek, since s1 khtm hogya to ab s2 ko wahi se resume krege, and s2 khtm hua to count increment hojayega bs.
        return count;
    }
}
// str1 = abababab
// str2 = abab
