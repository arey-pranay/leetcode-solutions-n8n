/* Node Structure
class Node{
    int data;
    Node left, right;
    Node(int key)
    {
        data = key;
        left = right = null;
    }
}
*/

class Solution {
    public boolean isSumProperty(Node root) {
        // har ek parent ka data = left.data + right.data
      if(root==null) return true;
      int lData = root.left == null ? 0 : root.left.data;
      int rData = root.right == null ? 0 : root.right.data;
      return (root.left==null && root.right==null) || (root.data == lData+rData && isSumProperty(root.left) && isSumProperty(root.right));

    }
}
