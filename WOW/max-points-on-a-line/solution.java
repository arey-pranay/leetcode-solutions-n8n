class Solution {
    public int maxPoints(int[][] points) {
        //normalize the slope using divide by gcd(hcf)
        int n = points.length;
        if(n<3) return n;
        int ans = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int x1 = points[i][0], y1 = points[i][1];
            int max = Integer.MIN_VALUE;
            HashMap<String, Integer> hm = new HashMap<>();
            for(int j=i+1;j<n;j++){
                int x2 = points[j][0], y2 = points[j][1];
                int dy= y2-y1, dx= x2-x1;
                int gcd = gcdOf(dx,dy);
                dy /= gcd; dx /= gcd;
                String slope = dy+","+dx;
                hm.put(slope,hm.getOrDefault(slope,0)+1);
                max = Math.max(max, hm.get(slope));                
            }
            ans = Math.max(ans,max+1);
        }
        return ans;
    }
    // hum saare points ka slope dekh rhe hai , agr vo reduce hokr same hogye to same line hai other wise not mtlb x1y1 x1y2 sb points ko sb se
    public int gcdOf(int a, int b){ 
        if(b==0) return a;
        return gcdOf(b,a%b);
    }
}