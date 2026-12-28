// Last updated: 12/28/2026, 5:37:09 PM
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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> resp = new ArrayList<>();
        helper(root, resp);
        return resp;
    }

    public void helper(TreeNode root, List<Integer> resp){
        if (root == null) return;
        resp.add(root.val);
        helper(root.left, resp);
        helper(root.right, resp);
    }
}