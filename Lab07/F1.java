import java.io.*;
import java.util.*;

public class F1 {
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

        ArrayList<ArrayList<Edge>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            long w = in.nextLong();
            adj.get(u).add(new Edge(v, w));
            adj.get(v).add(new Edge(u, w));
        }

        long[][] dist = new long[n + 1][2];
        for (int i = 1; i <= n; i++) {
            dist[i][0] = Long.MAX_VALUE;
            dist[i][1] = Long.MAX_VALUE;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        
        dist[s][0] = 0;
        pq.add(new Node(s, 0));
        
        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int u = curr.id;
            long d_u = curr.dist;
            
            if (d_u > dist[u][1]) continue;
            
            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                long new_d = d_u + edge.weight;
                
                if (new_d < dist[v][0]) {
                    long temp = dist[v][0];
                    dist[v][0] = new_d;
                    new_d = temp;
                    pq.add(new Node(v, dist[v][0]));
                }
                
                if (new_d > dist[v][0] && new_d < dist[v][1]) {
                    dist[v][1] = new_d;
                    pq.add(new Node(v, dist[v][1]));
                }
            }
        }
        
        if (dist[d][1] == Long.MAX_VALUE) {
            System.out.println("-1");
        } else {
            System.out.println(dist[d][1]);
        }
    }
}
