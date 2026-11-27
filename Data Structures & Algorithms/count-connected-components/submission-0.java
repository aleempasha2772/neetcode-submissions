class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] visited = new boolean[n];
        int components = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                components++;
                dfs(i, adj, visited);
            }
        }

        return components;
    }


    public void dfs(int start, List<List<Integer>> adj,boolean[] visited){
        visited[start] = true;

        for(int neighbor: adj.get(start)){
            if(!visited[neighbor]){
                dfs(neighbor, adj, visited);
            }
        }
    }
}
