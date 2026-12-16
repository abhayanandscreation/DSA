/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int s;
    public boolean isCompleteTree(TreeNode root) {
        s=size(root);
        return isCBT(root,1);
    }
    public int size(TreeNode root){
        if(root == null) return 0;
        int left = size(root.left);
        int right = size(root.right);
        return 1 + left+right;
        //1+size(root.left)+size(root.right);
    }
    public boolean isCBT(TreeNode root, int indx){
        if(root==null) return true;
        if(indx > s) return false;
        boolean left = isCBT(root.left, 2*indx);
        boolean right = isCBT(root.right, 2*indx+1);
        return left && right;
    }
}