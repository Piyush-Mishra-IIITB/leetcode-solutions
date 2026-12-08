/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp=headA;
        ListNode temp2=headB;
        while(temp!=null && temp2!=null){
            temp=temp.next;
            temp2=temp2.next;
        }
        if(temp==null){
            temp=headB;
        }
        if(temp2==null){
            temp2=headA;
        }
        while(temp!=null && temp2!=null){
            if(temp==temp2){
                return temp;
            }
            temp=temp.next;
            temp2=temp2.next;
        }
        if(temp==null){
            temp=headB;
        }
        if(temp2==null){
            temp2=headA;
        }
        while(temp!=null && temp2!=null){
            if(temp==temp2){
                return temp;
            }
            temp=temp.next;
            temp2=temp2.next;
        }
        return null;
    }
}