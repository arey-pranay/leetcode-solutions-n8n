class Solution {
    int[] fenwick = new int[20002]; // -10000 se 10000 tk ka store krna hai, so 20000 numbers, 1-based indexing ke liye 1 extra number => 20001. 20001 access krne ke liye 20002. fen[1] will store for -10000
    public List<Integer> countSmaller(int[] nums) {
        int n= nums.length;
        Integer[] ans = new Integer[n];
        
        // store the smaller elements to the right
        // mtlb rightmost waale se start krna hoga, and going left to add. and going right to update
        for(int i=n-1;i>=0;i--){
          int index = nums[i]+10000+1; // is i ka fenwick tree value kahan stored hai. fenwick tree value would be range me occurrence
          ans[i] = find(index-1); // kisi ka bhi answer find krne ke liye, apne aap se left ja ja ke pucho jumps maarke, jispe bhi aapka answer depend krta hai
          update(index); // to humko agr one mila, then we will go right from one and tell everyone that 1 mila. so do fenwick[index]++, index += (index % -index)
        }
        return Arrays.asList(ans);
    }
    private int find(int index){ // 6 ke liye humko 6 dekhna pdega fir 4 dekhna pdega
      int ans = 0;
      while(index>0){
        ans += fenwick[index]; //0 se 6 tk kitne numbers hai, utne hi number hai 7 se chhote
        index -= index&-index; //ikattha kiya answer, har index se, jinpe mai depend krta hu
      }
      return ans;
    }
    private void update(int index){ // 7 ke liye humko 8 update krna pdega, 
      while(index<20002){
        fenwick[index]++; // is index ki range ka ek elment mila hai
        index += index&-index; // update kara frequency, har index ka, jo mujhpe depend krte hai
      }
    }
}
