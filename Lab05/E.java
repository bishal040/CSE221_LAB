import java.io.*;
import java.util.*;

public class E {
    static class Reader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
 
        String next() throws IOException {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
 
        int nextInt() throws IOException {
            String s = next();
            if (s == null) return -1;
            return Integer.parseInt(s);
        }
    }

    public static void main(String[] args) throws IOException {
        Reader in = new Reader();
        PrintWriter out = new PrintWriter(System.out);
        solve(in, out);
        out.flush();
    }

    static void solve(Reader in, PrintWriter out) throws IOException {
        String nStr = in.next();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);
        int r = in.nextInt();
        
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }
        
        int[] order = new int[n];
        int[] parent = new int[n + 1];
        boolean[] visited = new boolean[n + 1];
        int head = 0, tail = 0;
        
        order[tail++] = r;
        visited[r] = true;
        
        while (head < tail) {
            int u = order[head++];
            for (int v : adj[u]) {
                if (!visited[v]) {
                    visited[v] = true;
                    parent[v] = u;
                    order[tail++] = v;
                }
            }
        }
        
        int[] size = new int[n + 1];
        Arrays.fill(size, 1);
        
        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            if (u != r) {
                size[parent[u]] += size[u];
            }
        }
        
        int q = in.nextInt();
        for (int i = 0; i < q; i++) {
            int x = in.nextInt();
            out.println(size[x]);
        }
    }
}
