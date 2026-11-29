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
    public boolean isValidBST(TreeNode root) {
        long min=Long.MIN_VALUE;
        long max=Long.MAX_VALUE;
        return check(root,min,max);
    }
    boolean check(TreeNode root,long min,long max){ 
        if(root==null){
            return true;
        }
        if((min>=root.val)||(max<=root.val)){
            return false;
        }
        return check(root.left,min,root.val) && check(root.right,root.val,max);
    }
}