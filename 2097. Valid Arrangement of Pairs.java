
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;

        int[][] result = new int[n][2];

        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            adj.computeIfAbsent(start, k -> new ArrayList<>()).add(end);

            outdegree.put(start, outdegree.getOrDefault(start, 0) + 1);
            indegree.put(end, indegree.getOrDefault(end, 0) + 1);
        }

        int startNode = pairs[0][0];

        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        List<Integer> eulerPath = new ArrayList<>();
        Deque<Integer> st = new ArrayDeque<>();

        st.push(startNode);

        while (!st.isEmpty()) {
            int curr = st.peek();

            if (adj.containsKey(curr) && !adj.get(curr).isEmpty()) {
                int ngbr = adj.get(curr).remove(adj.get(curr).size() - 1);
                st.push(ngbr);
            } else {
                eulerPath.add(st.pop());
            }
        }

        Collections.reverse(eulerPath);

        for (int i = 0; i < n; i++) {
            result[i][0] = eulerPath.get(i);
            result[i][1] = eulerPath.get(i + 1);
        }

        return result;
    }
}
