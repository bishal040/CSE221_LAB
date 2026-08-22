import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class H1 {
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
    static boolean[] visited;

    static boolean dfs(int u, int target) {
        if (u == target) return true;
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                if (dfs(v, target)) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        FastReader in = new FastReader();
        String nStr = in.next();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);
        String A = in.next();
        String B = in.next();

        adj = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            String word = in.next();
            if (word == null) break;
            int u = word.charAt(0) - 'A';
            int v = word.charAt(word.length() - 1) - 'A';
            adj.get(u).add(v);
        }

        if (A.equals(B)) {
            System.out.println("YES");
            return;
        }

        int startNode = A.charAt(A.length() - 1) - 'A';
        int targetNode = B.charAt(0) - 'A';

        visited = new boolean[26];
        if (dfs(startNode, targetNode)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
