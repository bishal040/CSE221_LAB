import java.io.*;
import java.util.*;

public class D {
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
        int m = in.nextInt();
        
        int[] U = new int[m];
        for (int i = 0; i < m; i++) {
            U[i] = in.nextInt();
        }
        
        int[] V = new int[m];
        for (int i = 0; i < m; i++) {
            V[i] = in.nextInt();
        }
        
        int[] degree = new int[n + 1];
        for (int i = 0; i < m; i++) {
            degree[U[i]]++;
            degree[V[i]]++;
        }
        
        int oddCount = 0;
        for (int i = 1; i <= n; i++) {
            if (degree[i] % 2 != 0) {
                oddCount++;
            }
        }
        
        if (oddCount == 0 || oddCount == 2) {
            out.println("YES");
        } else {
            out.println("NO");
        }
    }
}
