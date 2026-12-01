class Solution {
    public int minimumDistance(String word) {
        int n = word.length();
        int[] maxSavings = new int[26];// jb resting finger is character pe rkhi thi tb kitni maxSaving mili
        int totalDist = 0;
        for(int i=1;i<n;i++){
            char prev = word.charAt(i-1), curr = word.charAt(i);
            int dist = getDist(prev,curr); //2
            totalDist += dist; //2
            int[] newSavings = maxSavings.clone();
            for(int finger = 0;finger<26;finger++){
                int saving = dist - getDist((char)('A'+finger), curr);
                newSavings[prev-'A'] = Math.max(newSavings[prev-'A'],maxSavings[finger] + saving); //H wali finger resting bna denge
                //newSavings[H] = 2
                //newSavings[A] = 5
            }
            maxSavings = newSavings;
        }
        
        int bestSaving = 0;
        for(int saving : maxSavings){bestSaving = Math.max(bestSaving,saving);}
        return totalDist - bestSaving;
    }
    private int getDist(char c, char d){
        int x = c-'A'; int y = d-'A';
        return Math.abs(x/6 - y/6) + Math.abs(x%6 - y%6);  
    }
}

