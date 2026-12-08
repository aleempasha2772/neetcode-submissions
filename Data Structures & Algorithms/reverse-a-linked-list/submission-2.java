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
        // ListNode currentNode = head;
        // ListNode prev = null;
        // ListNode next = null;
        // if(head == null){
        //     return null;
        // }else{
        //     while(currentNode != null){
        //         next = currentNode.next;
        //         currentNode.next = prev;
        //         prev = currentNode;
        //         currentNode = next;
        //     }
        // }
        // return prev;

        if(head == null){
            return null;
        }

        ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
