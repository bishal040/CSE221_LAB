import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class A {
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
        String tStr = in.next();
        if (tStr == null) return;
        int T = Integer.parseInt(tStr);
        StringBuilder out = new StringBuilder();

        for (int t = 0; t < T; t++) {
            int n = in.nextInt();
            int m = in.nextInt();

            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            int[] inDegree = new int[n + 1];

            for (int i = 0; i < m; i++) {
                int u = in.nextInt();
                int v = in.nextInt();
                adj.get(u).add(v);
                inDegree[v]++;
            }

            Queue<Integer> q = new LinkedList<>();
            for (int i = 1; i <= n; i++) {
                if (inDegree[i] == 0) {
                    q.add(i);
                }
            }

            ArrayList<Integer> order = new ArrayList<>();
            while (!q.isEmpty()) {
                int u = q.poll();
                order.add(u);

                for (int v : adj.get(u)) {
                    inDegree[v]--;
                    if (inDegree[v] == 0) {
                        q.add(v);
                    }
                }
            }

            if (order.size() == n) {
                for (int i = 0; i < n; i++) {
                    out.append(order.get(i)).append(i == n - 1 ? "" : " ");
                }
                out.append("\n");
            } else {
                out.append("-1\n");
            }
        }
        System.out.print(out.toString());
    }
}
