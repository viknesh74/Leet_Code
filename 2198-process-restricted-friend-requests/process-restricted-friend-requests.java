class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int r1 = find(parent, requests[i][0]);
            int r2 = find(parent, requests[i][1]);

            if (r1 == r2) {
                ans[i] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int x = find(parent, res[0]);
                int y = find(parent, res[1]);

                if ((x == r1 && y == r2) || (x == r2 && y == r1)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                parent[r1] = r2;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private int find(int[] parent, int i) {
        if (parent[i] == i) {
            return i;
        }
        parent[i] = find(parent, parent[i]);
        return parent[i];
    }
}