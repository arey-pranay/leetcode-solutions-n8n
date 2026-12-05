class Solution {
    int MOD = (int)1e9 + 7;
    int[][] memo;
    public int numWays(int steps, int arrLen) {
        memo = new int[Math.min(arrLen,steps+1)][steps+1];
        for(int[] temp : memo) Arrays.fill(temp,-1);
        return func(0,0,steps,arrLen)%MOD;
    }

    
    private int func(int left, int right, int steps, int arrLen){
        int currPos = right-left;
        if(currPos<0 || currPos>=arrLen || currPos-steps > 0) return 0; //third check is: jahan hum khade hai, wahan se sb steps minus krdiye (mtlb left chle gye) to bhi agr 0 nhi pohch skte
        if(steps==0) return left==right ? 1 : 0;
        if(memo[currPos][steps]!=-1) return memo[currPos][steps];
        steps--;
        int ans = 0;
        ans = (ans + func(left+1,right,steps,arrLen)%MOD)%MOD; // < go left
        ans = (ans + func(left, right+1, steps, arrLen)%MOD)%MOD;// > go right
        ans = (ans + func(left,right,steps,arrLen)%MOD)%MOD; // . don't go anywhere
        return memo[currPos][steps+1]= ans; 
    }
}


