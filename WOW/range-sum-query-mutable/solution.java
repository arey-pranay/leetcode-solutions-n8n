class NumArray {
    int n;
    int[] seg;
    int[] nums;
    int low;
    int high;
    public NumArray(int[] nums) {
        n = nums.length;
        this.nums = nums;
        seg = new int[4*n];
        build(0,0,n-1);
    }
    private void build(int i, int low, int high){
        if(low==high){
            seg[i] = nums[low];
            return;
        }
        int mid = low + (high-low)/2;
        int lc = 2*i + 1, rc = 2*i + 2;
        
        build(lc,low,mid);
        build(rc,mid+1,high);
        seg[i] = seg[lc] + seg[rc]; // kyonki ye dono uske child values hai 
    }
    private void uH(int index, int val, int low, int high,  int i){
        if(low == high){ // ensure that it is a leaf node, and since we were following the correct path, we reached correct leaf node
            seg[i] = val;
            return;
        }
        int mid = low + (high-low)/2;
        int lc = 2*i + 1, rc = 2*i + 2;
        if(index <= mid) uH(index, val, low, mid, lc);
        else  uH(index, val, mid+1, high, rc);
        seg[i]  = seg[lc] + seg[rc];
        return ;
    }
    public void update(int index, int val) {
        uH(index,val,0,n-1,0); //updateHelper
    }
    private int sRH(int left, int right , int low , int high, int i){
        // invalid case
        if(high<left || low>right) return 0; //segment exists outside the needed bundary
        if(left<=low && right>=high) return seg[i];
        int lc = 2*i + 1, rc = 2*i + 2;
        int mid = low + (high-low)/2;
        return sRH(left,right,low,mid,lc) + sRH(left,right,mid+1,high,rc);
    }
    public int sumRange(int left, int right) {
        return sRH(left,right,0,n-1,0); // sumRangeHelper
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */