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
 class Quad{
    int max;
    int min;
    int sum;
    boolean isbst;
    Quad(int max, int min, int sum, boolean isbst){
        this.max=max;
        this.min=min;
        this.sum=sum;
        this.isbst=isbst;
    }
 }
class Solution {
    int maxsum;
    public int maxSumBST(TreeNode root) {
     helper(root);
     return maxsum;
    }
    public Quad helper(TreeNode root){
        if(root == null) return new Quad(Integer.MIN_VALUE, Integer.MAX_VALUE, 0, true);
        Quad lst = helper(root.left);
        Quad rst= helper(root.right);
        int mx = Math.max(root.val,(Math.max(lst.max,rst.max))); 
        int mn = Math.min(root.val,(Math.min(lst.min,rst.min)));
        int sum = root.val+lst.sum+rst.sum;
        boolean bst = lst.isbst && rst.isbst && (lst.max < root.val) && (rst.min > root.val);
        if(bst) maxsum= Math.max(maxsum, sum);
        return new Quad(mx, mn, sum, bst);
    }
}