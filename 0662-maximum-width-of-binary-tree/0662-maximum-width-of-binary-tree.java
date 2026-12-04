class Solution {
    public int widthOfBinaryTree(TreeNode root) {

        if(root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        Queue<Long> index = new LinkedList<>();

        q.add(root);
        index.add(0L);

        long ans = 0;

        while(!q.isEmpty()) {

            int size = q.size();
            long min = index.peek();
            long first = 0, last = 0;

            for(int i = 0; i < size; i++) {

                TreeNode curr = q.poll();
                long currIndex = index.poll() - min;

                if(i == 0) first = currIndex;
                if(i == size - 1) last = currIndex;

                if(curr.left != null) {
                    q.add(curr.left);
                    index.add(2 * currIndex + 1);
                }

                if(curr.right != null) {
                    q.add(curr.right);
                    index.add(2 * currIndex + 2);
                }
            }

            ans = Math.max(ans, last - first + 1);
        }

        return (int) ans;
    }
}