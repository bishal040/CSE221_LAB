import java.io.*;
import java.util.*;

public class C1 {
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
        long danger;
        public Node(int id, long danger) {
            this.id = id;
            this.danger = danger;
        }
        public int compareTo(Node other) {
            return Long.compare(this.danger, other.danger);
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

        long[] danger = new long[n + 1];
        Arrays.fill(danger, Long.MAX_VALUE);
        PriorityQueue<Node> pq = new PriorityQueue<>();
        
        danger[1] = 0;
        pq.add(new Node(1, 0));
        
        boolean[] visited = new boolean[n + 1];
        
        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int u = curr.id;
            
            if (visited[u]) continue;
            visited[u] = true;
            
            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                long w = edge.weight;
                
                long newDanger = Math.max(danger[u], w);
                if (newDanger < danger[v]) {
                    danger[v] = newDanger;
                    pq.add(new Node(v, danger[v]));
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (danger[i] == Long.MAX_VALUE) {
                sb.append("-1");
            } else {
                sb.append(danger[i]);
            }
            if (i < n) sb.append(" ");
        }
        System.out.println(sb.toString());
    }
}
