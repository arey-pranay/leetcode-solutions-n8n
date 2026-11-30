class Solution {
    int i = 0;
    int n ;
    public int evaluate(String s) {
        n = s.length();
        // (let x 2 (mult x (let x 3 y 4 (add x y))))
        // (let x 2 (mult x (let x 3 y 4 (add 3 4))
        // (let x 2 (mult x 7))
        // 14
        // x -> 2
        //     x * ()
        //         x->3 y->4
        //                 x+y
        //                 7
        //     x*7
        // 14
        // let ka last term solve krna hai
        return solve(s, new HashMap<>());
    }
    public int solve(String s, HashMap<String, Integer>  parent){
        while(s.charAt(i) == ' ') i++;
        if(s.charAt(i)!='('){
            int start=i;
            while(i<n && s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String t = s.substring(start,i);
            return Character.isLetter(t.charAt(0)) ? parent.get(t) : Integer.parseInt(t);
        }          
        i++;
        String op="";
        while(s.charAt(i) != ' ') op += s.charAt(i++);
        i++;
        
        if(op.equals("add") || op.equals("mult")){
            int a = solve(s,parent);
            int b = solve(s,parent);
            i++;
            return op.equals("add") ? a+b : a*b;
        }
        
        HashMap<String, Integer> inner = new HashMap<>(parent);
        while(true){
            while(s.charAt(i)==' ') i++;
            if(s.charAt(i)=='(') {int ans = solve(s,inner); i++; return ans;}
            int start = i;
            while(s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String key = s.substring(start,i); 
            if(s.charAt(i)==')'){ 
                i++; 
                return Character.isLetter(key.charAt(0)) ? inner.get(key) : Integer.parseInt(key);
            }
            inner.put(key, solve(s,inner));
        }
    }
}