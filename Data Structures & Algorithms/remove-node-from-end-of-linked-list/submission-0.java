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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        int length = 0;
        ListNode currentNode = head;
        if(currentNode == null){
            return null;
        }
        while(currentNode != null){
            currentNode = currentNode.next;
            length++;
        }

        if(length-n==0){
            return head.next;
        }
        currentNode = head;
        for(int i=1;i<length-n;i++){
           currentNode =  currentNode.next;
        }
        currentNode.next = currentNode.next.next;

        return head;


    }
}
