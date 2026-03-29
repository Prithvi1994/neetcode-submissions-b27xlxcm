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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> res = new ArrayList<>();
        if(root!=null)
            q.offer(root);
        // Add children to the queue 
        while(!q.isEmpty()) {
            int size = q.size();

            // TreeNode cur = q.poll();

            List<Integer> curLevel = new ArrayList<>();

            for(int i=0; i<size; i++) {
                TreeNode cur = q.poll();
                // if(cur != null) {
                curLevel.add(cur.val);

                if(cur.left!= null)
                    q.offer(cur.left);
                if(cur.right!= null)
                    q.offer(cur.right);
                
            }
            res.add(curLevel);
        }

        return res;
    }
}
