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
    public int maxDepth(TreeNode root) {

        // check tree me kable ek node to nahi he 
        // base case 
        if(root == null){
            return 0;
        }
            // Find left subtree depth
        int leftSubTreeAns = maxDepth(root.left);
            // Find right subtree depth
        int rightSubTreeAns = maxDepth(root.right);

        // return final ans 
        return 1 + Math.max(leftSubTreeAns , rightSubTreeAns);
        
    }
}