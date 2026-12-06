import java.util.*;

class Solution {

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, List<Integer>> graph = new HashMap<>();

        Map<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build graph and calculate outdegree - indegree
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>())
                 .add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);

            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {

                start = node;
                break;
            }
        }

        // Step 3: Hierholzer's Algorithm
        Stack<Integer> stack = new Stack<>();

        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            List<Integer> neighbors = graph.get(node);

            if (neighbors != null && !neighbors.isEmpty()) {

                int next = neighbors.remove(neighbors.size() - 1);

                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // Step 4: Reverse path
        Collections.reverse(path);

        // Step 5: Convert nodes into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}