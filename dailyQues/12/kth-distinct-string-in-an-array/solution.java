class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashSet<String> hs = new LinkedHashSet<>();
        HashSet<String> rem = new HashSet<>();
        for(String s : arr){
            if(!rem.contains(s) && !hs.contains(s)) hs.add(s);
            else if(hs.contains(s)){hs.remove(s); rem.add(s);}
        }
        for(String s : hs) if(--k==0) return s;
        return "";
    }
}