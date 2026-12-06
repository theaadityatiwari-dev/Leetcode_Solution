import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> netOut = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            netOut.put(u, netOut.getOrDefault(u, 0) + 1);
            netOut.put(v, netOut.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netOut.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        List<Integer> order = new ArrayList<>(pairs.length + 1);
        dfs(start, adj, order);
        Collections.reverse(order);

        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = order.get(i);
            ans[i][1] = order.get(i + 1);
        }
        return ans;
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<Integer> order) {
        Deque<Integer> edges = adj.get(u);
        while (edges != null && !edges.isEmpty()) {
            int v = edges.removeFirst();
            dfs(v, adj, order);
        }
        order.add(u);
    }
}