
//https://www.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1
class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        boolean[] visited=new boolean[adj.size()];
        Arrays.fill(visited,false);
        
        helper(0,adj,result,visited);
        return result;
        
    }
    public void helper(int v,
    ArrayList<ArrayList<Integer>> adj, 
    ArrayList<Integer> result,
    boolean[] visited){
        visited[v]=true;
        result.add(v);
        for(Integer item:adj.get(v)){
            if(visited[item]==false){
                helper(item,adj,result,visited);
            }
        }
        
        
        
        
    }
}