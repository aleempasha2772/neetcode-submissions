

class Solution {
    int dir[][] = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            return result;
        }

        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] pacificReachable = new boolean[rows][cols];
        boolean[][] atlanticReachable = new boolean[rows][cols];

        // dfs from top and bottom edges
        for (int i = 0; i < cols; i++) {
            dfs(heights, 0, i, Integer.MIN_VALUE, pacificReachable);
            dfs(heights, rows - 1, i, Integer.MIN_VALUE, atlanticReachable);
        }

        // dfs from left and right edges
        for (int i = 0; i < rows; i++) {
            dfs(heights, i, 0, Integer.MIN_VALUE, pacificReachable);
            dfs(heights, i, cols - 1, Integer.MIN_VALUE, atlanticReachable);
        }

        // preparing the result
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (pacificReachable[i][j] && atlanticReachable[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    public void dfs(int[][] matrix, int i, int j, int prev, boolean[][] ocean) {
        if (i < 0 || i >= ocean.length || j < 0 || j >= ocean[0].length) {
            return;
        }

        if (matrix[i][j] < prev || ocean[i][j]) {
            return;
        }

        ocean[i][j] = true;
        for (int[] d : dir) {
            dfs(matrix, i + d[0], j + d[1], matrix[i][j], ocean);
        }
    }
}