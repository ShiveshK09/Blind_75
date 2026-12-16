//https://leetcode.com/problems/merge-k-sorted-lists/
/**
Pattern name: Divide and Conquer + Merge Two Sorted Lists (Bottom-Up Pairwise Merging)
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
    public ListNode mergeKLists(ListNode[] lists) {
       int n=lists.length;
       if(n==0) return null;
       int interval=1;
       while(interval<n){
       for(int i=0;i+interval<n;i=i+2*interval){
       lists[i]=mergeTwolists(lists[i],lists[i+interval]);
           } 
        interval*=2;
          }
       return lists[0];
    }

    private ListNode mergeTwolists(ListNode list1,ListNode list2){
        ListNode ans=new ListNode(-1);
        ListNode cur=ans;
        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
                cur.next=list1;
                cur=cur.next;
                list1=list1.next;
            }
            else {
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
