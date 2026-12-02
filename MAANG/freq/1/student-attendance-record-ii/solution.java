class Solution {
    int[][][] memo;
    static int MOD = (int) 1e9 + 7; // e => raised to 
    public int checkRecord(int n) {
        memo = new int[2][3][n+1];
        for(int[][] d2 : memo)for(int[]d1 : d2) Arrays.fill(d1,-1);
        return func(0,0,n)%MOD;
    }
    public int func(int A, int L, int left){
        if(A==2 || L==3) return 0;
        if(left==0) return 1;
        if(memo[A][L][left] != -1) return memo[A][L][left];
        return memo[A][L][left--] =(int) (((long)func(A,0,left)%MOD + func(A+1,0,left)%MOD + func(A,L+1,left)%MOD)%MOD);
                                                        //present   + absent               + late
    }
}
