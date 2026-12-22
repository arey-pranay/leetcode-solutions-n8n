
class Solution {
    ArrayList<Integer> ans = new ArrayList<>();
    ArrayList<Integer> leafList = new ArrayList<>();
    public ArrayList<Integer> boundaryTraversal(Node root) {
      if(root==null) return ans;
      List<Integer> leftList = leftBoundary(root);
      leafView(root);
      List<Integer> rightList = rightBoundary(root);
      Collections.reverse(rightList);
      ans.add(root.data);
      if(isLeaf(root)) return ans;
      ans.addAll(leftList);
      ans.addAll(leafList);
      ans.addAll(rightList);
      return ans;
    }
    public List<Integer> leftBoundary(Node root){
      List<Integer> arr = new ArrayList<>();
      root = root.left;
      while(root != null){
        if(!isLeaf(root)) arr.add(root.data);
        if(root.left != null) root = root.left;
        else root = root.right;
      }
      return arr;
    }
   public List<Integer> rightBoundary(Node root){
      List<Integer> arr = new ArrayList<>();
      root = root.right;
      while(root != null){
        if(!isLeaf(root)) arr.add(root.data);
        if(root.right != null) root = root.right;
        else root = root.left;
      }
      return arr;
    }
    public void leafView(Node root){
      if(root==null) return;
      if(isLeaf(root))leafList.add(root.data);
      leafView(root.left);
      leafView(root.right);
    }
    public boolean isLeaf(Node root){
      return root.left == null && root.right==null;
    }
}
