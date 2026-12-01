class Solution {
    public int numIslands(char[][] grid) {
        
        int count=0;
        //boolean[][] visited=new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(i,j,grid);
                }
            }
        }
        return count;
        
    }
    public void dfs(int i,int j,char[][] grid){
        int[] row={0,-1,0,1}; 
        int col[]={-1,0,1,0};
        //visited[i][j]=true;
        grid[i][j]='0';
       // System.out.println(i+"..ij.."+j);
        for(int k=0;k<row.length;k++){
            int x=i+row[k],y=j+col[k];
            //System.out.println(x+"...."+y);
            if(x>=0 && x<grid.length && y>=0 && y<grid[0].length){
                if(grid[x][y]=='1'){
                   // System.out.println(x+"...."+y);
                dfs(x,y,grid);
            }
            }
            
        }
    }
}