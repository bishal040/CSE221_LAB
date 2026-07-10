import java.io.*;
import java.util.*;

public class F1 {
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
        int q = in.nextInt();

        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextLong();
        }

        for (int i = 0; i < q; i++) {
            long x = in.nextLong();
            long y = in.nextLong();

            int leftIdx = lowerBound(a, x);
            int rightIdx = upperBound(a, y);

            out.println(rightIdx - leftIdx);
        }
    }

    static int lowerBound(long[] a, long x) {
        int low = 0;
        int high = a.length - 1;
        int ans = a.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] >= x) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static int upperBound(long[] a, long y) {
        int low = 0;
        int high = a.length - 1;
        int ans = a.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] > y) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}
