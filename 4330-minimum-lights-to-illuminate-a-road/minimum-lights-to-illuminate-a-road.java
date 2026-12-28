class Solution {
    public int minLights(int[] a) {
        int n = a.length;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (a[i] > 0) {
                d[Math.max(0, i - a[i])]++;
                d[Math.min(n - 1, i + a[i]) + 1]--;
            }
        }
        int c = 0, s = 0, e = -1;
        for (int i = 0; i < n; i++) {
            s += d[i];
            if (s == 0 && i > e) {
                c++;
                e = i + 2;
            }
        }
        return c;
    }
}