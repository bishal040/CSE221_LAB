import java.io.*;
import java.util.*;

public class G1 {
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
        int k = in.nextInt();

        long[] a = new long[n];
        long maxElement = 0;
        long totalSum = 0;

        for (int i = 0; i < n; i++) {
            a[i] = in.nextLong();
            maxElement = Math.max(maxElement, a[i]);
            totalSum += a[i];
        }

        long low = maxElement;
        long high = totalSum;
        long ans = high;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (isValid(a, k, mid)) {
                ans = mid;
                high = mid - 1; // Try to find a smaller max sum
            } else {
                low = mid + 1; // Need a larger max sum
            }
        }

        out.println(ans);
    }

    static boolean isValid(long[] a, int k, long targetSum) {
        int count = 1;
        long currentSum = 0;

        for (int i = 0; i < a.length; i++) {
            if (currentSum + a[i] > targetSum) {
                count++;
                currentSum = a[i];
                if (count > k) {
                    return false;
                }
            } else {
                currentSum += a[i];
            }
        }
        return true;
    }
}
