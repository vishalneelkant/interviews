package org.vishal.interview.teradata;

// Given the root of a Binary Search Tree and two node n1 and n2, find the Lowest Common Ancestor (LCA).
// LCA is the deepest node that has both n1 and n2 as descendants.
/*
 *    20
 *   /  \
 *  10   30
 *  /\   / \
 * 5  15 25 35
 */

// 5 -> 10 -> 20  -> 10
// 35 -> 30 -> 20 -> 10

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}

public class BSTLowestCommonAncestor {

    static TreeNode LCA;

    public static TreeNode findLCA(TreeNode root, int n1, int n2) {

        if(find(root, n1, n2)){
            return LCA;
        }
        return null;
    }

    public static boolean find(TreeNode node, int n1, int n2){

        if(node==null){
            return false;
        }

        if(node.val == n1 || node.val == n2){
            return true;
        }

        boolean foundOnLeft = find(node.left, n1, n2);
        boolean foundOnRight = find(node.right, n1, n2);

        if(foundOnLeft && foundOnRight){
            LCA = node;
            return true;
        }

        return foundOnLeft || foundOnRight;

    }

    public static void main(String[] args) {
        // Example BST
        TreeNode root = new TreeNode(20);
        root.left = new TreeNode(10);
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(15);
        root.right.left = new TreeNode(25);
        root.right.right = new TreeNode(35);

        int n1 = 25, n2 = 35;
        TreeNode lca = findLCA(root, n1, n2);
        System.out.println("LCA of " + n1 + " and " + n2 + " is: " + lca.val);
    }
}
