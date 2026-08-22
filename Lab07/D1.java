import java.io.*;
import java.util.*;

public class D1 {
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

        long[] w = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            w[i] = in.nextLong();
        }

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            adj.get(u).add(v);
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        PriorityQueue<Node> pq = new PriorityQueue<>();
        
        dist[s] = w[s];
        pq.add(new Node(s, dist[s]));
        
        boolean[] visited = new boolean[n + 1];
        
        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int u = curr.id;
            
            if (visited[u]) continue;
            visited[u] = true;
            
            if (u == d) break;
            
            for (int v : adj.get(u)) {
                if (!visited[v] && dist[u] + w[v] < dist[v]) {
                    dist[v] = dist[u] + w[v];
                    pq.add(new Node(v, dist[v]));
                }
            }
        }
        
        if (dist[d] == Long.MAX_VALUE) {
            System.out.println("-1");
        } else {
            System.out.println(dist[d]);
        }
    }
}
