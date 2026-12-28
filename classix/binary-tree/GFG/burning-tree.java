/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    Node targetNode = null;
    public int minTime(Node root, int target) {
        // pehle iska graph bnalo, neighbours are children and parent
        // number of bfs iterations is the answer
        HashMap<Node, List<Node>> adj = new HashMap<>();
        build(root,adj,null,target);
        HashSet<Integer> vis = new HashSet<>();
        vis.add(target);
        Queue<Node> q = new LinkedList<>();
        int time = 0;
        q.add(targetNode);
        while(!q.isEmpty()){
          int sz = q.size();
          for(int i=0;i<sz;i++){
            Node curr = q.poll();
            List<Node> neighs = adj.get(curr);
            for(Node neigh : neighs){
              if(!vis.contains(neigh.data)){
                vis.add(neigh.data);
                q.add(neigh);
              }
            }
          }
          if(!q.isEmpty())time++;
        }
        return time;
    }
    private void build(Node root, HashMap<Node,List<Node>> adj, Node parent, int target){
      if(root==null) return;
      if(root.data == target) targetNode = root;
      List<Node> neigh = new ArrayList<>();
      if(parent != null) neigh.add(parent);
      if(root.left != null) neigh.add(root.left);
      if(root.right != null) neigh.add(root.right);
      adj.put(root,neigh);
      build(root.left,adj,root,target);
      build(root.right,adj,root,target);
    }
}
