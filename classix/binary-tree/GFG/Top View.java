class Solution {
    record Pair(int level, Node node){}
    public ArrayList<Integer> topView(Node root) {
        //top view mtlb har ek vertical level ka first node. (har column  ka)
        // root starts with col = 0, left me -1. and right me +1
        TreeMap<Integer,Integer> tm = new TreeMap<>();// har ek vertical order ka first encountered node
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0,root));
        while(!q.isEmpty()){
          Pair curr = q.poll();
          int currLevel = curr.level();
          Node currNode = curr.node();
          if(!tm.containsKey(currLevel)) tm.put(currLevel, currNode.data);
          if(currNode.left != null) q.add(new Pair(currLevel-1,currNode.left));
          if(currNode.right != null) q.add(new Pair(currLevel+1,currNode.right));
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int val : tm.values())ans.add(val);
        return ans;
    }
}
