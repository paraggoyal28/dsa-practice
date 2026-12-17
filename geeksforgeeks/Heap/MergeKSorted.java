/*
problem: https://leetcode.com/problems/merge-k-sorted-lists/description/?envType=study-plan-v2&envId=top-interview-150
author: parag kumar goyal
TC: O(nlogk), SC: O(k)
 */

import java.util.Comparator;
import java.util.PriorityQueue;

public class MergeKSorted {
	static class ListNode {
		int val;
		ListNode next;
		ListNode() {

		}
		ListNode(int val) {
			this.val = val;
			this.next = null;
		}
	}


	public ListNode mergeKLists(ListNode[] lists) {
		if (lists == null || lists.length == 0) {
			return null;
		}

		PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
				Comparator.comparingInt(node -> node.val)
		);

		for (ListNode head : lists) {
			if (head != null) {
				minHeap.offer(head);
			}
		}

		ListNode dummy = new ListNode(0);
		ListNode tail = dummy;

		while (!minHeap.isEmpty()) {
			ListNode smallest = minHeap.poll();
			if (smallest.next != null) {
				minHeap.offer(smallest.next);
			}
			tail.next = smallest;
			tail = tail.next;
		}

		return dummy.next;
	}

}
