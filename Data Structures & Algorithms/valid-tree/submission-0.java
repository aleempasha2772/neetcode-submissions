class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1){
            return false;
        }
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] e : edges){
            adjList.get(e[0]).add(e[1]);
            adjList.get(e[1]).add(e[0]);
        }

        Set<Integer> nodesVisited = new HashSet<>();
        if (!dfs(0, -1, adjList, nodesVisited)) return false;
        return nodesVisited.size() == n;
    }

    private boolean dfs(int node, int parent, List<List<Integer>> adj, Set<Integer> visited) {
        if (visited.contains(node)) return false; // cycle!
        visited.add(node);
        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue; // skip the edge we came from
            if (!dfs(neighbor, node, adj, visited)) return false;
        }
        return true;
    }
}
