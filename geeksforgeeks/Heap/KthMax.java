/*
problem: https://leetcode.com/problems/kth-largest-element-in-an-array/?envType=study-plan-v2&envId=top-interview-150
author: parag kumar goyal
TC: O(nlogk), SC: O(logk)
 */


import java.util.PriorityQueue;

class KthMax {
	public int findKthLargest(int[] nums, int k) {
		if (nums == null || k <= 0 || k > nums.length) {
			throw new IllegalArgumentException("Invalid input array or k");
		}

		PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);

		for (int i = 0; i < k; i++) {
			minHeap.offer(nums[i]);
		}

		for (int i = k; i < nums.length; i++) {
			if (!minHeap.isEmpty() && nums[i] > minHeap.peek()) {
				minHeap.poll();
				minHeap.offer(nums[i]);
			}
		}

		if (minHeap.isEmpty()) return -1;
		return minHeap.peek();
	}
}