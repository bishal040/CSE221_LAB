import java.io.*;
import java.util.*;

public class B1 {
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

    static long[] dijkstra(int start, int n, ArrayList<ArrayList<Edge>> adj) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        PriorityQueue<Node> pq = new PriorityQueue<>();
        
        dist[start] = 0;
        pq.add(new Node(start, 0));
        
        boolean[] visited = new boolean[n + 1];
        
        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int u = curr.id;
            
            if (visited[u]) continue;
            visited[u] = true;
            
            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                long weight = edge.weight;
                
                if (!visited[v] && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }
        
        return dist;
    }

    public static void main(String[] args) {
        FastReader in = new FastReader();
        String first = in.next();
        if (first == null) return;
        int n = Integer.parseInt(first);
        int m = in.nextInt();
        int s = in.nextInt();
        int t = in.nextInt();

        ArrayList<ArrayList<Edge>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            long w = in.nextLong();
            adj.get(u).add(new Edge(v, w));
        }

        long[] distA = dijkstra(s, n, adj);
        long[] distB = dijkstra(t, n, adj);

        long minTime = Long.MAX_VALUE;
        int bestNode = -1;

        for (int i = 1; i <= n; i++) {
            if (distA[i] != Long.MAX_VALUE && distB[i] != Long.MAX_VALUE) {
                long time = Math.max(distA[i], distB[i]);
                if (time < minTime) {
                    minTime = time;
                    bestNode = i;
                }
            }
        }

        if (bestNode == -1) {
            System.out.println("-1");
        } else {
            System.out.println(minTime + " " + bestNode);
        }
    }
}
