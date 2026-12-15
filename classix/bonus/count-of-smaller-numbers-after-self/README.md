# Count Of Smaller Numbers After Self

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Binary Search` `Divide and Conquer` `Binary Indexed Tree` `Segment Tree` `Merge Sort` `Ordered Set` `Treap`  
**Time:** O(n log n)  
**Space:** O(n)

---

## Solution (java)

```java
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

```

---

---
## Quick Revision
The problem requires counting the number of smaller elements for each element in an array from right to left.
We solve it using a Fenwick tree (Binary Indexed Tree) to efficiently calculate prefix sums.

## Intuition
The key insight is to process the array from right to left, and for each element, find the number of smaller elements to its right by querying the Fenwick tree. This approach works because the Fenwick tree allows us to update and query prefix sums efficiently.

## Algorithm
1. Initialize a Fenwick tree of size `n + 1` (where `n` is the size of the input array).
2. Process the input array from right to left:
	* For each element `nums[i]`, find its index in the Fenwick tree (`index = nums[i] + 10000 + 1`).
	* Query the Fenwick tree to find the number of smaller elements to the right of `nums[i]` (`find(index - 1)`).
	* Update the Fenwick tree by incrementing the frequency of the found index (`update(index)`).
3. Return the list of answers.

## Concept to Remember
* Fenwick tree (Binary Indexed Tree) allows efficient update and query of prefix sums.
* Prefix sums can be used to calculate cumulative sums efficiently.
* Processing an array from right to left can be beneficial for certain problems.

## Common Mistakes
* Failing to understand the Fenwick tree and its application.
* Misunderstanding the concept of prefix sums and cumulative sums.
* Not processing the array from right to left, leading to incorrect results.

## Complexity Analysis
- Time: O(n log n) / We process the array from right to left, and for each element, we query and update the Fenwick tree, resulting in O(n log n) time complexity.
- Space: O(n) / We use a Fenwick tree of size `n + 1` to store the prefix sums.

## Commented Code
```java
class Solution {
    int[] fenwick = new int[20002]; // Fenwick tree to store prefix sums

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        Integer[] ans = new Integer[n];

        // Process the array from right to left
        for (int i = n - 1; i >= 0; i--) {
            int index = nums[i] + 10000 + 1; // Find the index in the Fenwick tree
            ans[i] = find(index - 1); // Query the Fenwick tree to find smaller elements
            update(index); // Update the Fenwick tree
        }

        return Arrays.asList(ans);
    }

    private int find(int index) { // Find the number of smaller elements to the right
        int ans = 0;
        while (index > 0) {
            ans += fenwick[index]; // Add the frequency of the current index
            index -= index & -index; // Move to the next index
        }
        return ans;
    }

    private void update(int index) { // Update the Fenwick tree
        while (index < 20002) {
            fenwick[index]++; // Increment the frequency of the current index
            index += index & -index; // Move to the next index
        }
    }
}
```

## Interview Tips
* Make sure to understand the Fenwick tree and its application.
* Practice processing arrays from right to left for certain problems.
* Be aware of the time and space complexity of the solution.

## Revision Checklist
- [ ] Understand the Fenwick tree and its application.
- [ ] Practice processing arrays from right to left.
- [ ] Verify the time and space complexity of the solution.

## Similar Problems
* LeetCode: 303. Range Sum Query - Immutable
* LeetCode: 327. Count of Range Sum
* LeetCode: 1388. Pretend a Trie

## Tags
`Array` `Fenwick Tree` `Binary Indexed Tree` `Prefix Sums`
