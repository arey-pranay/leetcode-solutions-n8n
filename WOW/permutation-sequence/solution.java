//Contri se pta chlega ki 1 number ka start hona uss pure permutaions m kitna contribute kr rha hai , jese 123 m 1 2 kr rha hai : 123 aur 132.
class Solution {
    public String getPermutation(int n, int k) {
        if(--k==0 && n==1) return "1";
        List<Integer> available = new ArrayList<>();
        for(int i=1;i<=n;i++) available.add(i);
        return String.valueOf(solve(available, k, n-1, factOf(n-1), 0));
    }
    private int solve(List<Integer> available, int k, int choices, int contri, int ans){
        if(choices==0) return ans*10 + available.get(0); 
        int digit = available.remove(k/contri);
        return solve(available, k%contri, choices-1, contri/choices, ans*10 + digit);
    }
    private int factOf(int n){return n==1 ? 1 : n*factOf(n-1);}
}

// choices- first number fix krna hai, fir humko usko basis pe group btana hai
// factorial- pehla number fix kra, then n-1 choices then n-2 choices, etc etc
// digit-  // n=4 hai, then contri 6 hai (by each number), if k<6, then digit 1, 6 se 12 digit 2, 12 se 18 digit
// k - // ki humne kitne permutations cross krdiye hai, ki ab smaller group me konsa position chahiye , example 1-12 m se pehle 12th nikalna hai pr ab 7-12 m se 6th waala hai 12 
// contri and choices - // ab choices (n-1)! ki jagah (n-2)! and so on, kyuki 1234 m se 1 fix hogya 234 ka permutation check hoga ab and phie 12 fix 34 ka permute and ese hi
   
        // n numbers ki, kth permutation
        // in n=3
        // 1->2
        // 2->2
        // 3->2
        // in n=4
        // 1234
        // 1243
        // 1324
        // 1342
        // 1423
        // 1432
        
        
// Iterative Version:
//   if(--k==0 && n==1) return "1";
//         int choices = n-1; // first number fix krna hai, fir humko usko basis pe group btana hai
//         int contri = factOf(choices);  //pehla number fix kra, then n-1 choices then n-2 choices, etc etc
//         int ans = 0;
//         List<Integer> nums = new ArrayList<>();
//         for(int i=1;i<=n;i++) nums.add(i);
//         while(choices>0){
//             int digit = nums.remove(k/contri);
//             k = k%contri; // ki humne kitne permutations cross krdiye hai
//             contri /= choices--;
//             ans *= 10; ans+= digit;
//         }
//         ans *= 10; ans+= nums.get(0);
//         return String.valueOf(ans);