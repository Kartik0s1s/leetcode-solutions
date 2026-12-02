 import java.util.*;

class Solution {

    int[] parent;
    int[] size;

    public String smallestStringWithSwaps(
            String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Step 2: Connect indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step 3: Store component characters
        HashMap<Integer, PriorityQueue<Character>> map
                = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 4: Construct smallest string
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            sb.append(map.get(root).poll());
        }

        return sb.toString();
    }

    // Find with path compression
    public int find(int x) {

        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    // Union by size
    public void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {

            parent[rootA] = rootB;
            size[rootB] += size[rootA];

        } else {

            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }
}