import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).addLast(p[1]);
            balance.put(p[0], balance.getOrDefault(p[0], 0) + 1);
            balance.put(p[1], balance.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : balance.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        List<int[]> result = new ArrayList<>(pairs.length);
        dfs(start, adj, result);
        Collections.reverse(result);
        return result.toArray(new int[pairs.length][2]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> adj, List<int[]> result) {
        Deque<Integer> nexts = adj.get(u);
        while (nexts != null && !nexts.isEmpty()) {
            int v = nexts.removeFirst();
            dfs(v, adj, result);
            result.add(new int[]{u, v});
        }
    }
}