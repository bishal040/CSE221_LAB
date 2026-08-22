import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class D {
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
    }

    public static void main(String[] args) {
        FastReader in = new FastReader();
        String nStr = in.next();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] dist1 = new int[n + 1];
        int farthestNode1 = bfs(1, n, adj, dist1);

        int[] dist2 = new int[n + 1];
        int farthestNode2 = bfs(farthestNode1, n, adj, dist2);

        System.out.println(dist2[farthestNode2]);
        System.out.println(farthestNode1 + " " + farthestNode2);
    }

    static int bfs(int start, int n, ArrayList<ArrayList<Integer>> adj, int[] dist) {
        for (int i = 0; i <= n; i++) {
            dist[i] = -1;
        }
        int[] q = new int[n + 5];
        int head = 0, tail = 0;
        
        q[tail++] = start;
        dist[start] = 0;

        int farthestNode = start;
        int maxDist = 0;

        while (head < tail) {
            int u = q[head++];
            if (dist[u] > maxDist) {
                maxDist = dist[u];
                farthestNode = u;
            }

            for (int v : adj.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q[tail++] = v;
                }
            }
        }
        return farthestNode;
    }
}
