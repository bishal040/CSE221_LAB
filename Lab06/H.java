import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class H {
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
        String A = in.next();
        String B = in.next();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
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

        boolean[] visited = new boolean[26];
        int[] q = new int[30];
        int head = 0, tail = 0;

        q[tail++] = startNode;
        visited[startNode] = true;

        while (head < tail) {
            int u = q[head++];
            if (u == targetNode) {
                System.out.println("YES");
                return;
            }
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    q[tail++] = v;
                }
            }
        }

        System.out.println("NO");
    }
}
