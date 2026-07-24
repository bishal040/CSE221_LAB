import java.io.*;
import java.util.*;

public class C1 {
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
        int s = in.nextInt();
        int d = in.nextInt();
        
        int[] U = new int[m];
        for (int i = 0; i < m; i++) U[i] = in.nextInt();
        int[] V = new int[m];
        for (int i = 0; i < m; i++) V[i] = in.nextInt();
        
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            adj[U[i]].add(V[i]);
            adj[V[i]].add(U[i]);
        }
        
        int[] distS = new int[n + 1];
        Arrays.fill(distS, -1);
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        distS[s] = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj[u]) {
                if (distS[v] == -1) {
                    distS[v] = distS[u] + 1;
                    q.add(v);
                }
            }
        }
        
        if (distS[d] == -1) {
            out.println("-1");
            return;
        }
        
        int[] distD = new int[n + 1];
        Arrays.fill(distD, -1);
        q.add(d);
        distD[d] = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj[u]) {
                if (distD[v] == -1) {
                    distD[v] = distD[u] + 1;
                    q.add(v);
                }
            }
        }
        
        List<Integer> path = new ArrayList<>();
        int curr = s;
        path.add(curr);
        
        while (curr != d) {
            int nextNode = Integer.MAX_VALUE;
            for (int v : adj[curr]) {
                if (distS[v] == distS[curr] + 1 && distS[v] + distD[v] == distS[d]) {
                    nextNode = Math.min(nextNode, v);
                }
            }
            curr = nextNode;
            path.add(curr);
        }
        
        out.println(distS[d]);
        for (int i = 0; i < path.size(); i++) {
            out.print(path.get(i) + (i == path.size() - 1 ? "" : " "));
        }
        out.println();
    }
}
