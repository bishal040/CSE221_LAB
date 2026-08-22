import java.io.*;
import java.util.*;

public class A1 {
    static class Edge {
        int to;
        long weight;
        public Edge(int to, long weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        int id;
        long dist;
        public Node(int id, long dist) {
            this.id = id;
            this.dist = dist;
        }
        public int compareTo(Node other) {
            return Long.compare(this.dist, other.dist);
        }
    }

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
        
        long nextLong() {
            return Long.parseLong(next());
        }
    }

    public static void main(String[] args) {
        FastReader in = new FastReader();
        String first = in.next();
        if (first == null) return;
        int n = Integer.parseInt(first);
        int m = in.nextInt();
        int s = in.nextInt();
        int d = in.nextInt();

        int[] U = new int[m];
        int[] V = new int[m];
        long[] W = new long[m];

        for (int i = 0; i < m; i++) {
            U[i] = in.nextInt();
        }
        for (int i = 0; i < m; i++) {
            V[i] = in.nextInt();
        }
        for (int i = 0; i < m; i++) {
            W[i] = in.nextLong();
        }

        ArrayList<ArrayList<Edge>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            adj.get(U[i]).add(new Edge(V[i], W[i]));
        }

        long[] dist = new long[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        dist[s] = 0;
        pq.add(new Node(s, 0));

        boolean[] visited = new boolean[n + 1];

        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int u = curr.id;

            if (visited[u]) continue;
            visited[u] = true;

            if (u == d) break;

            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                long weight = edge.weight;

                if (!visited[v] && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }

        if (dist[d] == Long.MAX_VALUE) {
            System.out.println("-1");
        } else {
            System.out.println(dist[d]);
            ArrayList<Integer> path = new ArrayList<>();
            int curr = d;
            while (curr != -1) {
                path.add(curr);
                curr = parent[curr];
            }
            StringBuilder sb = new StringBuilder();
            for (int i = path.size() - 1; i >= 0; i--) {
                sb.append(path.get(i)).append(i == 0 ? "" : " ");
            }
            System.out.println(sb.toString());
        }
    }
}
