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
    Map<Integer, Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0; i<inorder.length; i++){
            map.put(inorder[i], i);
        }
        int left = 0;
        int right = inorder.length-1;
        int currRoot = 0;
        return treeHelper(preorder, currRoot, left, right);
    }
    private TreeNode treeHelper(int[] preorder, int currRoot, int left, int right){
        TreeNode root = new TreeNode(preorder[currRoot]);
        int mid = map.get(preorder[currRoot]);

        if(mid > left){
            root.left = treeHelper(preorder, currRoot+1,left, mid-1);
        }
        if(mid < right){
            root.right = treeHelper(preorder, currRoot + mid - left + 1, mid+1, right);
        }
        return root;
    }
}