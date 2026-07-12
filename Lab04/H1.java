import java.io.*;
import java.util.*;

public class H1 {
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
    
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static void solve(Reader in, PrintWriter out) throws IOException {
        int n = in.nextInt();
        int q = in.nextInt();
        
        int[][] adj = new int[n + 1][];
        for (int i = 1; i <= n; i++) {
            int[] temp = new int[n];
            int count = 0;
            for (int j = 1; j <= n; j++) {
                if (i != j && gcd(i, j) == 1) {
                    temp[count++] = j;
                }
            }
            adj[i] = Arrays.copyOf(temp, count);
        }
        
        for (int i = 0; i < q; i++) {
            int x = in.nextInt();
            int k = in.nextInt();
            if (k <= adj[x].length) {
                out.println(adj[x][k - 1]);
            } else {
                out.println("-1");
            }
        }
    }
}
