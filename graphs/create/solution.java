//introduction to graph
//  It is same like tree with difference that 
        // - one node can connect to multiple other nodes
        // - nodes can be un-directional and directional
        //  example 
        //here give some examples with graph drawn and arraylist representation


// how to represent a graph - Matrix [][] or ArrayList<ArrayList>

//matrix
//       1      
//   2       3
//       4
//the above is a graph with 6-e and 4-v (assume there are 4 edges connecting each of them)
// 4 X 4 matrix
//   1   2   3  4
// 1 0   1   1  1
// 2 1   0   1  0
// 3 1    1  0   1 
// 4 1   1   1  0
//time v*v  space v*v
//same way arraylist but it is dynamic.
// 1--->2,3,4
// 2--->1,3,4
// 3--->1,2,4
// 4---->1,2,3
//
//code
// here we see that if 1-2 is true , then 2-1 is also true
// arr[i][j]=1 , then arr[j][i] also be 1
//user send array, i , j and value to be placed at a position

import java.utils.*;
public static void graph(int[][] arr, int i,int j , int val){
    if(val==-1){
        return;
    }
    arr[i-1][j-1]=val;
     arr[j-1][i-1]=val;
}

public static void graphList( List<List<Integer>> arr, int i,int j , int val){
    if(val==-1){
        return;
    }
    arr.get(i-1).add(j);
    arr.get(j-1).add(i);
    //0  [2,3,4]
    //here we dont need to have 1 to represent nodes connection.
    // 1 ---> 2 ,3,4  shows that one is connected to 2,3 and 4
     //arr[j-1][i-1]=val;
}
public static void AdjMatrix(String[] args){
    int e=4,v=4;
    int arr[][]=new int[v][v];
    for(int rows[]:arr){
        Arrays.fill(rows,0);
    }
    graph(arr,1,2,1);
    graph(arr,1,3,1);
    graph(arr,1,4,1);
    graph(arr,1,5,1);
    //and so on
}

public static void AdjList(String[] args){
    int e=4,v=4;
    List<List<Integer>> arr=new ArrayList<>();
    //initialize the inner list
    for(int i=1;i<=v;i++){
        arr.add(new ArrayList<>());
    }
    // for(int rows:arr){
    //     Collections.fill(rows,0);
    // }
    graphList(arr,1,2,);
    graphList(arr,1,3,);
    graphList(arr,1,4,);
    //graphList(arr,1,5,);
    //and so on
    

}