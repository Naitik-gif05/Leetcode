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
    public ListNode reverseKGroup(ListNode head, int k) {
        //check length of LL
        int len = 0;
        ListNode temp = head;

        while(temp!=null){
            len++;
            temp = temp.next;
        }
        if(len<k){
            return head;
        }
        //first K-len group ko reverse karna h

        ListNode prev = null;
        ListNode curr = head;

        for(int i=1; i<=k; i++){
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;

        }

        //remaining list ko recursion se solve karwana hai

        ListNode recursionKAnsKaHead = reverseKGroup(curr,k);
        //join both list
        head.next = recursionKAnsKaHead;
        //LL is reversed as per ques demand
        return prev;

    }
}