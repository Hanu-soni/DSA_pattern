// https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph-having-unit-distance/1
class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        // code here
        
        
        if(src==dest)return 0;
        int min=Integer.MAX_VALUE;
        boolean flag=false;
        //array of distance
        //array of visited
        boolean visited[]=new boolean[adj.size()];
        int distance[]=new int[adj.size()];
        for(int i=0;i<adj.size();i++){
            visited[i]=false;
            distance[i]=0;
        }
        Queue<Integer> queue=new LinkedList<>();
        queue.add(src);
        visited[src]=true;
        distance[src]=0;
        while(!queue.isEmpty()){
            int curr=queue.poll();
            for(int i=0;i<adj.get(curr).size();i++){
                int n=adj.get(curr).get(i);
                if(visited[n]==false){
                     visited[n]=true;
                    distance[n]=distance[curr]+1;
                    queue.add(n);
                }
                if(n==dest){
                    flag=true;
                    min=Math.min(min,distance[n]);
                }
            }
            
        }
        if(flag==true)return min;
        return -1;
        
    }
}