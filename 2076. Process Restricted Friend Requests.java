class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int parent1 = dsu.findParent(u);
            int parent2 = dsu.findParent(v);

            boolean canBeFriends = true;

            if (parent1 != parent2) {
                for (int[] restriction : restrictions) {
                    int rootX = dsu.findParent(restriction[0]);
                    int rootY = dsu.findParent(restriction[1]);

                    if ((rootX == parent1 && rootY == parent2) || (rootX == parent2 && rootY == parent1)) {
                        canBeFriends = false;
                        break;
                    }
                }
            }

            if (canBeFriends) {
                dsu.unionByRank(u, v);
            }

            result[i] = canBeFriends;

        }

        return result;
    }
}

class DSU {
    public int[] parent;
    int[] rank;

    DSU(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    public int findParent(int node) {
        if (parent[node] == node)
            return node;

        parent[node] = findParent(parent[node]);

        return parent[node];
    }

    public void unionByRank(int u, int v) {
        int node1Parent = findParent(u);
        int node2Parent = findParent(v);

        if (node1Parent == node2Parent)
            return;

        if (rank[node1Parent] > rank[node2Parent]) {
            parent[node2Parent] = node1Parent;
        } else if (rank[node1Parent] < rank[node2Parent]) {
            parent[node1Parent] = node2Parent;
        } else {
            parent[node2Parent] = node1Parent;
            rank[node1Parent]++;
        }
    }
}
