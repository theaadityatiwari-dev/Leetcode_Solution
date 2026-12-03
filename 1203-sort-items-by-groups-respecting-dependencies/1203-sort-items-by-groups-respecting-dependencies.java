import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        int[] itemInDegree = new int[n];

        List<Set<Integer>> groupGraph = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) groupGraph.add(new HashSet<>());
        int[] groupInDegree = new int[totalGroups];

        for (int v = 0; v < n; v++) {
            int gv = group[v];
            for (int u : beforeItems.get(v)) {
                itemGraph.get(u).add(v);
                itemInDegree[v]++;

                int gu = group[u];
                if (gu != gv && groupGraph.get(gu).add(gv)) {
                    groupInDegree[gv]++;
                }
            }
        }

        List<Integer> groupOrder = topoSortGroups(totalGroups, groupGraph, groupInDegree);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSortItems(n, itemGraph, itemInDegree);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = groupedItems.get(g);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }

    private List<Integer> topoSortGroups(int size, List<Set<Integer>> adj, int[] inDegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>(size);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : adj.get(curr)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order.size() == size ? order : Collections.emptyList();
    }

    private List<Integer> topoSortItems(int size, List<List<Integer>> adj, int[] inDegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>(size);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : adj.get(curr)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order.size() == size ? order : Collections.emptyList();
    }
}