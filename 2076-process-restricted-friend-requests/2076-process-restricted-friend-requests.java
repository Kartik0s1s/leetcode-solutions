class Solution {

    int[] parent;
    int[] size;

    public boolean[] friendRequests(int n,
                                    int[][] restrictions,
                                    int[][] requests) {

        parent = new int[n];
        size = new int[n];

        // Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already connected
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = restriction[0];
                int y = restriction[1];

                int px = find(x);
                int py = find(y);

                if ((px == pu && py == pv) ||
                    (px == pv && py == pu)) {

                    valid = false;
                    break;
                }
            }

            // Merge only if valid
            if (valid) {
                union(u, v);
            }

            result[i] = valid;
        }

        return result;
    }

    // Path compression
    public int find(int node) {

        if (parent[node] == node) {
            return node;
        }

        return parent[node] = find(parent[node]);
    }

    // Union by size
    public void union(int u, int v) {

        int pu = find(u);
        int pv = find(v);

        if (pu == pv) return;

        if (size[pu] < size[pv]) {

            parent[pu] = pv;
            size[pv] += size[pu];

        } else {

            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}