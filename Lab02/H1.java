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
        long k = in.nextLong();

        long[] a = new long[n];
        long maxElement = 0;

        for (int i = 0; i < n; i++) {
            a[i] = in.nextLong();
            maxElement = Math.max(maxElement, a[i]);
        }

        long low = 1;
        long high = maxElement;
        long ans = -1;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (isValid(a, k, mid)) {
                ans = mid;
                low = mid + 1; // Try to find a larger length
            } else {
                high = mid - 1; // Length is too big, need smaller length
            }
        }

        out.println(ans);
    }

    static boolean isValid(long[] ropes, long k, long length) {
        long count = 0;
        for (int i = 0; i < ropes.length; i++) {
            count += ropes[i] / length;
        }
        return count >= k;
    }
}
