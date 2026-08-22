import java.io.*;
import java.util.*;

public class E1 {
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
        int parity;
        long dist;
        public Node(int id, int parity, long dist) {
            this.id = id;
            this.parity = parity;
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

        long[][] dist = new long[n + 1][2];
        for (int i = 1; i <= n; i++) {
            dist[i][0] = Long.MAX_VALUE;
            dist[i][1] = Long.MAX_VALUE;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        
        dist[1][0] = 0;
        dist[1][1] = 0;
        pq.add(new Node(1, 0, 0));
        pq.add(new Node(1, 1, 0));
        
        boolean[][] visited = new boolean[n + 1][2];
        
        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int u = curr.id;
            int p = curr.parity;
            
            if (visited[u][p]) continue;
            visited[u][p] = true;
            
            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                long w = edge.weight;
                int edgeParity = (int)(w % 2);
                
                if (edgeParity != p) {
                    if (!visited[v][edgeParity] && dist[u][p] + w < dist[v][edgeParity]) {
                        dist[v][edgeParity] = dist[u][p] + w;
                        pq.add(new Node(v, edgeParity, dist[v][edgeParity]));
                    }
                }
            }
        }
        
        long ans = Math.min(dist[n][0], dist[n][1]);
        if (ans == Long.MAX_VALUE) {
            System.out.println("-1");
        } else {
            System.out.println(ans);
        }
    }
}
