
import java.util.*;

class Solution {
    List<Integer> path = new ArrayList<>();
    Map<Integer, Deque<Integer>> graph = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build graph and calculate degrees
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        // Construct answer
        int[][] ans = new int[pairs.length][2];

        int idx = 0;

        for (int i = path.size() - 1; i > 0; i--) {
            ans[idx][0] = path.get(i);
            ans[idx][1] = path.get(i - 1);
            idx++;
        }

        return ans;
    }

    private void dfs(int node) {

        Deque<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.pollFirst();
            dfs(next);
        }

        path.add(node);
    }
}
