//https://leetcode.com/problems/remove-nth-node-from-end-of-list/
/**
Pattern name: Recursion + Backtracking (Reverse Traversal)
Approach: Recursive DFS – Count nodes from the end and delete the target node while returning from recursion.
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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null) return null;
        ListNode newhead=new ListNode(-1);
        newhead.next=head;
        dfs(newhead,n+1);
        return newhead.next;
    }

    private int dfs(ListNode node,int k){
        if(node==null) return 0;
        int index=1+dfs(node.next,k);
        if(index==k){
            node.next=node.next.next;
        }
        return index;
    }
}
