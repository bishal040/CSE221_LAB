import java.io.*;
import java.util.*;

public class G1 {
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
        String tStr = in.next();
        if (tStr == null) return;
        int t = Integer.parseInt(tStr);
        
        StringBuilder out = new StringBuilder();
        
        for (int tc = 0; tc < t; tc++) {
            int n = in.nextInt();
            int m = in.nextInt();
            
            int[] u = new int[m];
            int[] v = new int[m];
            long[] w = new long[m];
            
            for (int i = 0; i < m; i++) {
                u[i] = in.nextInt();
                v[i] = in.nextInt();
                w[i] = in.nextLong();
            }
            
            long[] dist = new long[n + 1];
            Arrays.fill(dist, Long.MAX_VALUE);
            dist[1] = 0;
            
            for (int i = 1; i < n; i++) {
                boolean updated = false;
                for (int j = 0; j < m; j++) {
                    if (dist[u[j]] != Long.MAX_VALUE && dist[u[j]] + w[j] < dist[v[j]]) {
                        dist[v[j]] = dist[u[j]] + w[j];
                        updated = true;
                    }
                }
                if (!updated) break;
            }
            
            out.append(dist[n]).append("\n");
        }
        System.out.print(out);
    }
}
