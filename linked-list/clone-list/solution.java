// 5. Clone a linked list with random pointers

// Input = 1->2->3->4->5->NULL
// Random pointerns 1->3, 2->1, 3->5, 4->3, 5->2

import java.util.*;
class Node {
    int data;
    Node next;
    Node random;

    Node(int data,int random) {
        this.data = data;
        this.next = null;
        this.random=random;
    }
}


class Element {
    int data;
    Node next;
    int random;

    Element(int data,int random,Node next) {
        this.data = data;
        this.next = null;
        this.random=random;
    }
}
class List {
    Node head;

   

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void random(Node head){
        //first store all values of list
        ArrayList<Element> nodesval=new ArrayList<>();
        while(head!=null){
            Element item=new Element(head.data,head.random,head.next);
            nodesval.add(item);
            head=head.next;
        }

        //create new list out of that
        Node result=new Node(-1,-1);
        for(int i=0;i<nodesval.length;i++){
            Element item=nodesval.get(i);
            Node node =new Node(item.data,item.random,item.next);
            result.next=node;
            result=result.next;
        }
        return result;
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        
    }
}