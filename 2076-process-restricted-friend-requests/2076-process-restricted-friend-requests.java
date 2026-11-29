class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(p, requests[i][0]);
            int v = find(p, requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean ok = true;

            for (int[] r : restrictions) {
                int a = find(p, r[0]);
                int b = find(p, r[1]);

                if ((a == u && b == v) || (a == v && b == u)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                p[u] = v;
                ans[i] = true;
            }
        }

        return ans;
    }

    private int find(int[] p, int x) {
        if (p[x] != x)
            p[x] = find(p, p[x]);

        return p[x];
    }
}