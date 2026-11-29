class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int m = mat.length;
        int n = Math.min(mat[0].length,k);
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());// max bahar nikaalna hai, kyuki min store krne hai. k size ki hogi tb jo answer hai to .peek() se aajayega.
        pq.add(0);
        for(int[] row :mat){ // jo bhi k smallest sums honge pichhle run ke 
            PriorityQueue<Integer> nextPq = new PriorityQueue<>(Collections.reverseOrder());
            for(int sum : pq){
                for(int i=0;i<n;i++){
                    int newSum = sum + row[i];
                    nextPq.add(newSum);
                    if(nextPq.size() > k) nextPq.poll();
                }
            }
            pq = nextPq;
        }
        return pq.poll();
    }
}