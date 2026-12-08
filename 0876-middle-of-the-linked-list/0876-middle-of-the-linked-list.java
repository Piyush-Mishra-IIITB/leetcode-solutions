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
    public ListNode middleNode(ListNode head) {
        ListNode temp=head;
        ListNode temp2=head.next;
        while(temp2!=null&& temp2.next!=null){
            temp=temp.next;
            temp2=temp2.next.next;
        }
        if(temp2==null){
            return temp;
        }else{
            return temp.next;
        }
    }
}