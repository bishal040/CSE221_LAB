import java.io.*;
import java.util.*;

public class D1 {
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
        int k = in.nextInt();
        
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        
        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            adj[u].add(v);
        }
        
        int[] parentS = new int[n + 1];
        int[] distS = new int[n + 1];
        Arrays.fill(distS, -1);
        Queue<Integer> q = new LinkedList<>();
        
        q.add(s);
        distS[s] = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == k) break; // Optimization
            for (int v : adj[u]) {
                if (distS[v] == -1) {
                    distS[v] = distS[u] + 1;
                    parentS[v] = u;
                    q.add(v);
                }
            }
        }
        
        if (distS[k] == -1) {
            out.println("-1");
            return;
        }
        
        int[] parentK = new int[n + 1];
        int[] distK = new int[n + 1];
        Arrays.fill(distK, -1);
        q.clear();
        q.add(k);
        distK[k] = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == d) break;
            for (int v : adj[u]) {
                if (distK[v] == -1) {
                    distK[v] = distK[u] + 1;
                    parentK[v] = u;
                    q.add(v);
                }
            }
        }
        
        if (distK[d] == -1) {
            out.println("-1");
            return;
        }
        
        out.println(distS[k] + distK[d]);
        
        List<Integer> path1 = new ArrayList<>();
        int curr = k;
        while (curr != s) {
            path1.add(curr);
            curr = parentS[curr];
        }
        path1.add(s);
        Collections.reverse(path1);
        
        List<Integer> path2 = new ArrayList<>();
        curr = d;
        while (curr != k) {
            path2.add(curr);
            curr = parentK[curr];
        }
        path2.add(k);
        Collections.reverse(path2);
        
        for (int i = 0; i < path1.size(); i++) {
            out.print(path1.get(i) + (i == path1.size() - 1 && path2.size() == 1 ? "" : " "));
        }
        for (int i = 1; i < path2.size(); i++) { // Skip the first element which is k
            out.print(path2.get(i) + (i == path2.size() - 1 ? "" : " "));
        }
        out.println();
    }
}
