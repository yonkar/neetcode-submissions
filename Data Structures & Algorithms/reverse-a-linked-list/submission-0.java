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
   public ListNode reverseList(ListNode head) {

        //prev	Previous node
        ListNode prev = null;

        //curr	Current node
        ListNode current =  head;

        //next	Temporarily saves the next node
        ListNode next;

        while(current!=null){

            next = current.next;

            current.next = prev;

            prev = current;

            current = next;
        }
        return prev;
    }
}
