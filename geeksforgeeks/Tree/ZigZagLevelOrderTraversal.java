/*
problem: https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/description/?envType=study-plan-v2&envId=top-interview-150
author: parag kumar goyal
TC: O(n) where n is the number of nodes
SC: O(n) where n is the number of nodes
 */

import com.sun.source.tree.Tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public class ZigZagLevelOrderTraversal {
  static class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) {this.val = val;}
    TreeNode(int val, TreeNode left, TreeNode right) {
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  private static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
    List<List<Integer>> ans = new ArrayList<>();
    if (root == null) return ans;
    Queue<TreeNode> q = new ArrayDeque<>();
    q.offer(root);
    boolean isLeftToRight = true;
    while (!q.isEmpty()) {
      int sz = q.size();
      List<Integer> res = new ArrayList<>(sz);
      for (int i = 0; i < sz; ++i) {
        TreeNode current = q.poll();
        res.add(current.val);
        if (current.left != null) {
          q.offer(current.left);
        }
        if (current.right != null) {
          q.offer(current.right);
        }
      }
      if (!isLeftToRight) {
        Collections.reverse(res);
      }
	  ans.add(res);
	  isLeftToRight = !isLeftToRight;
    }
	return ans;
  }

  public static void main(String[] args){
	  TreeNode root = new TreeNode(1);
	  root.left = new TreeNode(2);
	  root.right = new TreeNode(3);
	  root.left.left = new TreeNode(4);
	  root.right.left = new TreeNode(5);
	  root.left.left.right = new TreeNode(6);
	  root.left.left.left = new TreeNode(8);
	  root.right.left.left = new TreeNode(7);
	  List<List<Integer>> zigzagOrder = zigzagLevelOrder(root);
	  for (List<Integer> level : zigzagOrder) {
		  for (int node: level) {
			  System.out.print(node + " ");
		  }
		  System.out.println();
	  }
  }
}

