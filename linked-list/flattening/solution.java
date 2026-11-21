// 10. Flattening a linked list

// Input: 1 -> 3 -> 7
//        |    |
//        2    4
//        |
//        6

// Output: 1->2->3->4->6->7

// data , val , bottom
class Solution{
    public Node flatten(Node head){
        //store all in array 
        ArrayList<Integer> data=new ArrayList<>();
        data=recurse(head,data);
        //create new list
        Node result=new Node(-1);
        for(int i=0;i<data.length;i++){
            result.next=new Node(data.get(i));
        }
        return result;
    }
    public ArrayList<Integer> recurse(Node head, ArrayList<Integer>  data){
        if(head==null){
            return data;
        }
        data.add(head.val);
        if(head.bottom!=null){
            if(head.bottom.val<head.next.val){
                data=recurse(head.bottom,data);
            }
            else{
                data= recurse(head.next,data);
            }
        }
        return recurse(head.next,data);
        //recurse()
    }
}

