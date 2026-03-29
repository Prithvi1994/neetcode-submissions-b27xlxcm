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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();
        if(root!=null)
            q.offer(root);
        // Add children to the queue 
        while(!q.isEmpty()) {
            int size = q.size();

            Integer curLevelEnd = Integer.MIN_VALUE;

            for(int i=0; i<size; i++) {
                TreeNode cur = q.poll();
                curLevelEnd = cur.val;

                if(cur.left!= null)
                    q.offer(cur.left);
                if(cur.right!= null)
                    q.offer(cur.right);
                
            }
            res.add(curLevelEnd);
        }

        return res;
    }
    
}
