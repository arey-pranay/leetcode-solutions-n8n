class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n-1;
        while(s<e){
            int m = s + (e-s)/2;
            if(nums[s] < nums[m] && nums[m] < nums[e]) return nums[s];
            else if(nums[e] < nums[m]) s = m+1; // right me kahi messup hua, right hi jaana
            else if(nums[s] < nums[m]) e = m;   // left me kahi smaller hai, left hi jaana
            else e--; //mid is smaller than both ends. 
        }
        return nums[s];
    }
}

// [4, 5, 6, 7, 0, 1, 2] 
// s               m  e

