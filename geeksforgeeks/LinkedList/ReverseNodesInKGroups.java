/*
problem: https://leetcode.com/problems/reverse-nodes-in-k-group/description/?envType=study-plan-v2&envId=top-interview-150
author: parag kumar goyal
TC: O(n), SC: O(n/k)
 */

public class ReverseNodesInKGroups {
	static class ListNode {
		int val;
		ListNode next;
		ListNode() {}
		ListNode(int val) {this.val = val;}
		ListNode(int val, ListNode next) {this.val = val; this.next = next;}
	}

	private boolean hasKNodes(ListNode head, int k) {
		ListNode curr = head;
		int cnt = 0;
		while (curr != null && cnt < k) {
			curr = curr.next;
			cnt++;
		}
		return cnt == k;
	}

	public ListNode reverseKGroups(ListNode head, int k) {
		if (head == null || k <= 1 || !hasKNodes(head, k)) {
			return head;
		}

		ListNode curr = head;
		ListNode prev = null;
		int cnt = 0;

		while (curr != null && cnt < k) {
			ListNode nxt = curr.next;
			curr.next = prev;
			prev = curr;
			curr = nxt;
			cnt++;
		}

		head.next = reverseKGroups(curr, k);
		return prev;
	}
}


