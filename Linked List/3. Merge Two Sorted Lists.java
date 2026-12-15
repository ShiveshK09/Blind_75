//https://leetcode.com/problems/merge-two-sorted-lists/
/**
Pattern: Two Pointers + Dummy Node (Linked List Merge)
Main concept: Merge two sorted linked lists into one sorted linked list by comparing their values and connecting the smaller node first.
**/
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
        ListNode ans=new ListNode(-1);
        ListNode cur=ans;
        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
                cur.next=list1;
                cur=cur.next;
                list1=list1.next;
            }
            else{
                cur.next=list2;
                cur=cur.next;
                list2=list2.next;
            }
        }
        if(list1==null) cur.next=list2;
        if(list2==null) cur.next=list1;
        return ans.next;
    }
}
