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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode slow=head;
        ListNode p=slow;
        ListNode fast=head.next;
        while(fast!=null){
            if(slow.val==fast.val){
                if(slow.next==fast){
                    slow.next=null;
                }
                fast=fast.next;
            }else{
                if(slow.next!=fast){
                    slow.next=fast;
                }
                slow=slow.next;
                fast=fast.next;
            }

        }
        return p;
    }
}