class Solution {
    public int maxLevelSum(TreeNode root) {
        if(root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int maxSum = Integer.MIN_VALUE;
        int level = 0;
        int ans = 0;

        while(!q.isEmpty()) {
            int size = q.size();
            int sum = 0;
            level++;

            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                sum += curr.val;

                if(curr.left != null) {
                    q.add(curr.left);
                }

                if(curr.right != null) {
                    q.add(curr.right);
                }
            }

            if(sum > maxSum) {
                maxSum = sum;
                ans = level;
            }
        }

        return ans;
    }
}