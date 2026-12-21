class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length(), n2 = s2.length();
        Boolean[][][] memo = new Boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0, s1, s2, memo);
    }

    private boolean dfs(int i, int j, int diff, String s1, String s2, Boolean[][][] memo) {
        int n1 = s1.length(), n2 = s2.length();
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        if (i < n1 && j < n2 && diff == 0 && s1.charAt(i) == s2.charAt(j) && !Character.isDigit(s1.charAt(i))) {
            if (dfs(i + 1, j + 1, 0, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        if (i < n1 && !Character.isDigit(s1.charAt(i)) && diff < 0) {
            if (dfs(i + 1, j, diff + 1, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        if (j < n2 && !Character.isDigit(s2.charAt(j)) && diff > 0) {
            if (dfs(i, j + 1, diff - 1, s1, s2, memo)) {
                return memo[i][j][diff + 1000] = true;
            }
        }

        if (i < n1 && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        if (j < n2 && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val, s1, s2, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}