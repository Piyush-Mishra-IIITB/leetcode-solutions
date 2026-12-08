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
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        int ind=1;
        ListNode odd=new ListNode(-1);
        ListNode even=new ListNode(-1);
        ListNode temp=odd;
        ListNode temp2=even;
        ListNode var=head;
        while(var!=null){
            ListNode next=var.next;
            if(ind%2==0){
                temp2.next=var;
                temp2=temp2.next;
            }else{
                temp.next=var;
                temp=temp.next;
            }
            ind++;
            var.next=null;
            var=next;
        }
        ListNode p=odd.next;
        while(p.next!=null){
            p=p.next;
        }
        p.next=even.next;
        return odd.next;
    }
}