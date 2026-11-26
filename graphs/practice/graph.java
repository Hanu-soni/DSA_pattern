// M[][] = {{‘1’, ‘1’, ‘0’, ‘0’, ‘0’},
//          {‘0’, ‘1’, ‘0’, ‘0’, ‘1’},
//          {‘1’, ‘0’, ‘0’, ‘1’, ‘1’},
//          {‘0’, ‘0’, ‘0’, ‘0’, ‘0’},
//          {‘1’, ‘0’, ‘1’, ‘1’, ‘0’}}

void island(List<List<Integer>> arr){
    boolean[][] visited=new boolean[arr.length][arr.length]; 
    // int row[]=new int[];
    //  int col[]=new int[];
    int[] row={-1,-1,-1,0,0,1,1,1};
    int[] col={-1,0,1,-1,1,-1,0,1};


    int count=0;
    for(int i=0;i<visited.length;i++){
        for(int j=0;j<visited.length;j++){
            if(arr[i][j]!=true){
                count++;
                helper(0,0,arr,visited);
            }
        }
    }
    
    return count;
}




void helper(i,j,arr,visited){
    visited[i][j]=true;
    int curr=arr[i][j];

}














//position=(1,3) and target(5,1); n=6
// 0 0 0 0 0 0
// 0 0 0 1 0 0
// 0 0 0 0 0 0
// 0 0 0 0 0 0
// 0 0 0 0 0 0
// 0 5 0 0 0 0

//think from curr pos where night can go
//[0,2,3]...
//[5,5,2]...
//









