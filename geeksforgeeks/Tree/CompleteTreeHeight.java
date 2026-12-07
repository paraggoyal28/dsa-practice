/*
problem: https://leetcode.com/problems/count-complete-tree-nodes/description/?envType=study-plan-v2&envId=top-interview-150
author: parag kumar goyal
TC: O((logn)^2)
SC: O(logn)
 */



public class CompleteTreeHeight {
	static class TreeNode {
		int val;
		TreeNode left, right;
		TreeNode(int val) {
			this.val = val;
			this.left = null;
			this.right = null;
		}
	}
	private static int height(TreeNode root) {
		return root == null ? -1: 1 + height(root.left);
	}

	public static int countNodes(TreeNode root) {
		if (root == null) return 0;
		int h = height(root);
		int cnt = 0;
		while (root != null) {
			int rightHeight = height(root.right);
			if (rightHeight == h-1) {
				// last node lies in right child
				cnt += (1 << (h));
				root = root.right;
			} else {
				// last node lies in left child
				cnt += (1 << (h-1));
				root = root.left;
			}
			h--;
		}

		return cnt;
	}
	public static void main(String[] args){
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		root.left.left = new TreeNode(4);
		root.left.right = new TreeNode(5);
		root.right.left = new TreeNode(6);
		System.out.println(countNodes(root));

		root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		root.left.left = new TreeNode(5);
		System.out.println(countNodes(root));
	}
}
