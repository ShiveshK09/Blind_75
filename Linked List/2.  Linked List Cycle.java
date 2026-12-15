//https://leetcode.com/problems/linked-list-cycle/
/**
Pattern: Floyd's Cycle Detection Algorithm (Fast & Slow Pointers)
Technique: Two Pointers / Tortoise and Hare Algorithm.
**/
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        if(head==null || head.next==null) return false;
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            if(fast==null && fast.next==null) return false;
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast) return true;
        }
     return false;
    }
}
