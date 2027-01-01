/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        return func(1,n);
    }
    public int func(int s, int e){
        int mid = s + (e-s)/2; 
        if(s==e) return s;
        if(isBadVersion(mid)) return func(s,mid);
        return func(mid+1, e);
    }
}