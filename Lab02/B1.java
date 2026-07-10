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

        long nextLong() throws IOException {
            String s = next();
            if (s == null) return -1;
            return Long.parseLong(s);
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
        long k = in.nextLong();

        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextLong();
        }

        long[] b = new long[m];
        for (int i = 0; i < m; i++) {
            b[i] = in.nextLong();
        }

        int i = 0;
        int j = m - 1;
        long minDiff = Long.MAX_VALUE;
        int bestI = -1;
        int bestJ = -1;

        while (i < n && j >= 0) {
            long sum = a[i] + b[j];
            long diff = Math.abs(sum - k);

            if (diff < minDiff) {
                minDiff = diff;
                bestI = i;
                bestJ = j;
            }

            if (sum == k) {
                break;
            } else if (sum < k) {
                i++;
            } else {
                j--;
            }
        }

        out.println((bestI + 1) + " " + (bestJ + 1));
    }
}
