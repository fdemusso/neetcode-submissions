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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {


        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        ListNode current1 = list1;
        ListNode current2 = list2;

        while (current1 != null && current2 !=null){


            if (current1.val <= current2.val){

                tail.next = current1;
                tail = current1;
                current1 = current1.next;
            
            }else if ( current1.val > current2.val){

                tail.next = current2;
                tail = current2;
                current2 = current2.next;

            }

        }

        if (current1 == null){

            tail.next = current2;
        }else{
            tail.next = current1;
        }

        return dummy.next;

        
    }
}