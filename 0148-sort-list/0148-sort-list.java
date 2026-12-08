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
    public ListNode sortList(ListNode head) {
       if(head==null || head.next==null){
           return head;
       }

       ListNode mid=middle(head);
       ListNode next=mid.next;
       mid.next=null;

       ListNode first=sortList(head);
       ListNode second=sortList(next);

       return merge(first,second);
    }

    public ListNode middle(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    public ListNode merge(ListNode first,ListNode second){
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;

        while(first!=null && second!=null){
            if(first.val<=second.val){
                temp.next=first;
                first=first.next;
            }
            else{
                temp.next=second;
                second=second.next;
            }
            temp=temp.next;
        }

        if(first!=null) temp.next=first;
        if(second!=null) temp.next=second;

        return dummy.next;
    }
}
