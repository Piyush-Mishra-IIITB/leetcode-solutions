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
    public int getDecimalValue(ListNode head) {
        ListNode r=rev(head);
        return helper(r);
    }
    public int helper(ListNode head){
        ListNode temp=head;
        int val=0;
        int i=0;
        while(temp!=null){
             val+=temp.val*Math.pow(2,i);
             i++;
             temp=temp.next;
        }
        return val;
    }
    public ListNode rev(ListNode head){
        ListNode prev=null;
        ListNode temp=head;
        while(temp!=null){
            ListNode next=temp.next;
            temp.next=prev;
            prev=temp;
            temp=next;
        }
        return prev;
    }
}