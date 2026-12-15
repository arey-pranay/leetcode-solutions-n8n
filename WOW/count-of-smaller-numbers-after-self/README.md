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
The problem requires counting the number of smaller elements to the right of each element in the given array. This can be solved using a Fenwick tree (also known as a Binary Indexed Tree) to efficiently query the cumulative sum of smaller elements.

## Intuition
The key insight is that we can use the Fenwick tree to store the cumulative sum of smaller elements to the right of each index. By using the binary representation of the index, we can efficiently query the cumulative sum of smaller elements in a specific range.

## Algorithm
1. Initialize a Fenwick tree of size 20002 to store the cumulative sum of smaller elements.
2. Iterate over the input array from right to left.
3. For each element, calculate its index in the Fenwick tree by adding 10000 to the element value.
4. Use the `find` method to query the cumulative sum of smaller elements to the right of the current index.
5. Use the `update` method to update the Fenwick tree by incrementing the cumulative sum of smaller elements in the range covered by the current index.
6. Store the result of the query in the `ans` array.
7. Repeat steps 3-6 for all elements in the input array.
8. Return the `ans` array as the result.

## Concept to Remember
* **Fenwick Tree**: A data structure that allows efficient querying of cumulative sums over a range.
* **Binary Indexed Tree**: A variant of the Fenwick tree that uses binary representation to optimize queries.
* **Cumulative Sum**: The sum of values in a range, including the values at the boundaries.

## Common Mistakes
* **Incorrect Fenwick tree size**: Make sure to initialize the Fenwick tree with the correct size to accommodate all possible index values.
* **Incorrect index calculation**: Double-check the calculation of the index in the Fenwick tree to ensure it matches the element value.
* **Inefficient query**: Use the `find` method to query the cumulative sum of smaller elements, rather than iterating over the range manually.
* **Inconsistent update**: Update the Fenwick tree consistently by incrementing the cumulative sum of smaller elements in the range covered by the current index.

## Complexity Analysis
- Time: O(n log n) / The algorithm iterates over the input array twice: once for the query and once for the update.
- Space: O(n) / The Fenwick tree and the `ans` array require additional space proportional to the input size.

## Commented Code
```java
class Solution {
    int[] fenwick = new int[20002]; // Initialize Fenwick tree of size 20002

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        Integer[] ans = new Integer[n];

        // Iterate over the input array from right to left
        for (int i = n - 1; i >= 0; i--) {
            int index = nums[i] + 10000 + 1; // Calculate index in Fenwick tree

            // Query cumulative sum of smaller elements to the right
            ans[i] = find(index - 1);

            // Update Fenwick tree
            update(index);
        }

        return Arrays.asList(ans);
    }

    private int find(int index) {
        int ans = 0;
        while (index > 0) {
            ans += fenwick[index]; // Query cumulative sum of smaller elements
            index -= index & -index; // Use binary representation to optimize query
        }
        return ans;
    }

    private void update(int index) {
        while (index < 20002) {
            fenwick[index]++; // Update cumulative sum of smaller elements
            index += index & -index; // Use binary representation to optimize update
        }
    }
}
```

## Interview Tips
* Make sure to understand the problem statement and requirements.
* Be familiar with the Fenwick tree data structure and its applications.
* Practice implementing the Fenwick tree from scratch to improve your coding skills.
* Pay attention to the nuances of the problem, such as the index calculation and query/update methods.
* Use a systematic approach to tackle the problem, breaking it down into smaller sub-problems.

## Revision Checklist
- [ ] Understand the problem statement and requirements.
- [ ] Implement the Fenwick tree from scratch to improve coding skills.
- [ ] Practice using the Fenwick tree to solve related problems.
- [ ] Review and refine the solution to ensure correctness and efficiency.

## Similar Problems
* **307. Range Sum Query - Mutable**: Similar problem that uses a Fenwick tree to efficiently query cumulative sums.
* **303. Range Sum Query 2D - Immutable**: Extension of the previous problem that uses a Fenwick tree to query cumulative sums over a 2D array.
* **327. Coordinate Update**: Similar problem that uses a Fenwick tree to update cumulative sums over a grid.

## Tags
`Array` `Hash Map` `Fenwick Tree` `Binary Indexed Tree` `Cumulative Sum` `Query` `Update` `Data Structure` `Algorithm` `Problem Solving`
