/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode swapNodes(ListNode head, int k) {
       //take three pointers
       //first , slow , fast
       ListNode first=head,slow=head;
       //reach to k with first.
       for(int i=1;i<k;i++){
        first=first.next;
       }
       
       //fast-->first and slow-->head
       ListNode fast=first;
       while(fast.next!=null){
        fast=fast.next;
        slow=slow.next;
       }
       int temp=first.val;
       first.val=slow.val;
       slow.val=temp;

       return head;
       //move--fast upto end and slow until then to next
       //ultimately diff between fast and slow becomes k 
        
    }
}