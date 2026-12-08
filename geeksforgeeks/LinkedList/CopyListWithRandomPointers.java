/*
problem: https://leetcode.com/problems/copy-list-with-random-pointer/description/?envType=study-plan-v2&envId=top-interview-150
author: parag kumar goyal
TC: O(n), SC: O(1)
 */


import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

public class CopyListWithRandomPointers {
  static class Node {
    int value;
    Node next;
    Node random;
    Node(int value) {
      this.value = value;
    }
  }

  private static Node copy(Node root) {
    if (root == null) return null;
    Node current = root;
    while (current != null) {
      Node nxt = current.next;
      Node newNode = new Node(current.value);
      current.next = newNode;
      newNode.next = nxt;
      current = nxt;
    }
    current = root;
    while (current != null) {
      if (current.random != null) {
        current.next.random = current.random.next;
      }
      current = current.next.next;
    }
    Node copiedHead = root.next;
    current = root;
    while (current != null) {
      Node copy = current.next;
      current.next = copy.next;
      if (copy.next != null) {
        copy.next = copy.next.next;
      }
      current = current.next;
    }
    return copiedHead;
  }

  private static boolean isValidRandomListCopy(Node origHead, Node copyHead) {
    if (origHead == null && copyHead == null) {
      return true;
    }
    if (origHead == null || copyHead == null) {
      return false;
    }

    Map<Node, Node> nodeMap = new IdentityHashMap<>();
    Node origCurr = origHead;
    Node copyCurr = copyHead;

    while (origCurr != null && copyCurr != null) {
      if (origCurr == copyCurr || origCurr.value != copyCurr.value) {
        return false;
      }
      nodeMap.put(origCurr, copyCurr);
      origCurr = origCurr.next;
      copyCurr = copyCurr.next;
    }

    // Both lists must have the exact same length
    if (origCurr != null || copyCurr != null) {
      return false;
    }

    // Verify random pointers map to the exact corresponding cloned node
    origCurr = origHead;
    copyCurr = copyHead;
    while (origCurr != null) {
      if (origCurr.random == null) {
        if (copyCurr.random != null) {
          return false;
        }
      } else {
        Node expectedRandomCopy = nodeMap.get(origCurr.random);
        if (copyCurr.random != expectedRandomCopy || copyCurr.random == origCurr.random) {
          return false;
        }
      }
      origCurr = origCurr.next;
      copyCurr = copyCurr.next;
    }

    return true;
  }

  public static void main(String[] args){
    Node root = new Node(1);
    root.next = new Node(2);
    root.next.next = new Node(3);
    root.next.next.next = new Node(4);
    root.next.next.next.next = new Node(5);
    root.random = root.next.next;
    root.next.random = root;
    root.next.next.random = root;
    root.next.next.next.random = root.next;
    root.next.next.next.next.random = root.next.next.next;
    Node copiedRoot = copy(root);
	if (isValidRandomListCopy(root, copiedRoot)) {
		System.out.println("Successfully Copied");
	} else {
		System.err.println("Failed to copy");
	}
  }
}