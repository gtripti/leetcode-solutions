// Last updated: 12/28/2026, 5:37:28 PM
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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> resp = new ArrayList<>();
        helper(root, resp);
        return resp;
    }

    public void helper(TreeNode root, List<Integer> resp){
        if(root == null) return;
        helper(root.left, resp);
        resp.add(root.val);
        helper(root.right, resp);
    }
}