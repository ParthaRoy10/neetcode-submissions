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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        

        int rem = 0;

        ListNode dummy = new ListNode();
        ListNode head = dummy;

        while(l1 != null && l2 != null){
            
            int sum = l1.val+l2.val+rem;

            ListNode temp = new ListNode(sum%10);
            rem = sum / 10;

            head.next = temp;

            l1 = l1.next;
            l2 = l2.next;

            head = head.next;
        }

        while(l1 != null){
            int sum = l1.val + rem;
            rem = sum / 10;

            ListNode temp = new ListNode(sum%10);


            head.next = temp;
            l1 = l1.next;
            head = head.next;
        }

        while(l2 != null){
            int sum = l2.val + rem;
            rem = sum / 10;
            ListNode temp = new ListNode(sum%10);

            head.next = temp;
            l2=l2.next;
            head = head.next;
        }

        if(rem != 0){
            ListNode tmp = new ListNode(rem);

            head.next = tmp;
        }

        return dummy.next;
    }
}
