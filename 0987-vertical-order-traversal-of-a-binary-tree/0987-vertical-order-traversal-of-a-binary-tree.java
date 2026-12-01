class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> nodes = new ArrayList<>();
        dfs(root, 0, 0, nodes);

        Collections.sort(nodes, (a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0]; // column
            if (a[1] != b[1]) return a[1] - b[1]; // row
            return a[2] - b[2];                     // value
        });

        List<List<Integer>> result = new ArrayList<>();
        int prevCol = Integer.MIN_VALUE;

        for (int[] node : nodes) {
            int col = node[0];
            int val = node[2];

            if (col != prevCol) {
                result.add(new ArrayList<>());
                prevCol = col;
            }

            result.get(result.size() - 1).add(val);
        }

        return result;
    }

    private void dfs(TreeNode root, int row, int col, List<int[]> nodes) {
        if (root == null) return;

        nodes.add(new int[]{col, row, root.val});

        dfs(root.left, row + 1, col - 1, nodes);
        dfs(root.right, row + 1, col + 1, nodes);
    }
}