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
    public boolean isEvenOddTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int level=0;
        while(!q.isEmpty()){
            int size = q.size();
            int prev = (level%2==0) ? Integer.MIN_VALUE : Integer.MAX_VALUE;

            for(int i=0;i<size;i++){
                TreeNode p = q.poll();
                int val = p.val;
                if(level%2==0){
                    if(val%2==0 || prev>=val){
                        return false;
                    }
                }
                else{
                    if(val%2!=0 || prev<=val){
                        return false;
                    }
                }
                prev=val;

                if(p.left!=null){
                    q.add(p.left);
                }
                if(p.right!=null){
                    q.add(p.right);
                }
            }
            level++;
        }
        return true;
    }
}