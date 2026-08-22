import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;
import java.util.Collections;

public class A1 {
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
    static int[] color; // 0 = unvisited, 1 = visiting, 2 = visited
    static ArrayList<Integer> order;
    static boolean hasCycle;

    static void dfs(int u) {
        color[u] = 1;
        for (int v : adj.get(u)) {
            if (color[v] == 0) {
                dfs(v);
            } else if (color[v] == 1) {
                hasCycle = true;
            }
        }
        color[u] = 2;
        order.add(u);
    }

    public static void main(String[] args) {
        FastReader in = new FastReader();
        String tStr = in.next();
        if (tStr == null) return;
        int T = Integer.parseInt(tStr);
        StringBuilder out = new StringBuilder();

        for (int t = 0; t < T; t++) {
            int n = in.nextInt();
            int m = in.nextInt();

            adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                int u = in.nextInt();
                int v = in.nextInt();
                adj.get(u).add(v);
            }

            color = new int[n + 1];
            order = new ArrayList<>();
            hasCycle = false;

            for (int i = 1; i <= n; i++) {
                if (color[i] == 0) {
                    dfs(i);
                }
            }

            if (hasCycle) {
                out.append("-1\n");
            } else {
                Collections.reverse(order);
                for (int i = 0; i < n; i++) {
                    out.append(order.get(i)).append(i == n - 1 ? "" : " ");
                }
                out.append("\n");
            }
        }
        System.out.print(out.toString());
    }
}
