import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class B1 {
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

    static ArrayList<ArrayList<Integer>> adj;
    static int[] color;
    static int[] counts;

    static void dfs(int u, int c) {
        color[u] = c;
        counts[c]++;
        for (int v : adj.get(u)) {
            if (color[v] == -1) {
                dfs(v, 1 - c);
            }
        }
    }

    public static void main(String[] args) {
        FastReader in = new FastReader();
        String nStr = in.next();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);
        int m = in.nextInt();

        adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        color = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            color[i] = -1;
        }

        long ans = 0;

        for (int i = 1; i <= n; i++) {
            if (color[i] == -1) {
                counts = new int[2];
                dfs(i, 0);
                ans += Math.max(counts[0], counts[1]);
            }
        }

        System.out.println(ans);
    }
}
