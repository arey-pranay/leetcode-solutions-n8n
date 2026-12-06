class Solution {
    int[] arr;
    int n;
    int[][] memo;
    public int minDifficulty(int[] jobDif, int d) {
        n = jobDif.length;
        if(n < d) return -1;
        arr = jobDif;
        memo = new int[n][d+1];
        for(int[] temp : memo) Arrays.fill(temp,-1);
        
        // // jobs cant be skipped, l to r        
        // agr max boundary pe nhi hai, then max + both boundaries ke d-1 numbers ka combination
        return func(0,d);
    }
    
    private int func(int index, int days){ // hum kis index pr khade hai aur hume kitne aur days cover krne hai
        if(memo[index][days]!=-1) return memo[index][days];
        if(days==1){
            int maxNum = 0;
            for(int i=index;i<n;i++)maxNum = Math.max(maxNum, arr[i]);
            return memo[index][days] = maxNum;
        }
        int ans = Integer.MAX_VALUE;
        int maxNum =  0;
        for(int i=index; i<=n-days; i++){ // last me days no. of tasks bachne chahiye, because we need to use all D days.
            maxNum = Math.max(maxNum, arr[i]);
            int rem = func(i+1, days-1);
            ans = Math.min(ans, maxNum+rem);
        }
        return memo[index][days] = ans;
    }
}
