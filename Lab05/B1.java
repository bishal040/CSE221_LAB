import java.io.*;
import java.util.*;

public class B1 {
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

        String tStr = in.next();
        if (tStr == null) return;
        int t = Integer.parseInt(tStr);
        
        while (t-- > 0) {
            solve(in, out);
        }
        out.flush();
    }

    static void solve(Reader in, PrintWriter out) throws IOException {
        int n = in.nextInt();
        int m = in.nextInt();
        
        int[] U = new int[m];
        for (int i = 0; i < m; i++) {
            U[i] = in.nextInt();
        }
        
        int[] V = new int[m];
        for (int i = 0; i < m; i++) {
            V[i] = in.nextInt();
        }
        
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        
        for (int i = 0; i < m; i++) {
            int u = U[i];
            int v = V[i];
            adj[u].add(v);
            adj[v].add(u);
        }
        
        for (int i = 1; i <= n; i++) {
            Collections.sort(adj[i]);
        }
        
        boolean[] visited = new boolean[n + 1];
        List<Integer> traversal = new ArrayList<>();
        
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (!visited[u]) {
                visited[u] = true;
                traversal.add(u);
                
                // Push neighbors in reverse order to process them in ascending order
                for (int i = adj[u].size() - 1; i >= 0; i--) {
                    int v = adj[u].get(i);
                    if (!visited[v]) {
                        stack.push(v);
                    }
                }
            }
        }
        
        for (int i = 0; i < traversal.size(); i++) {
            out.print(traversal.get(i) + (i == traversal.size() - 1 ? "" : " "));
        }
        out.println();
    }
}
