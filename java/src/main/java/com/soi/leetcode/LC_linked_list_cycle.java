package com.soi.leetcode;

/**
 * <a href="https://leetcode.com/problems/linked-list-cycle">linked-list-cycle</a>
 */
public class LC_linked_list_cycle {
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) return true;
        }
        return false;
    }

    /**
     * Floyd's cycle detection algorithm
     */

    class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }
}
