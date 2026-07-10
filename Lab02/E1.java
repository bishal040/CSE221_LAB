import java.io.*;
import java.util.*;

public class E1 {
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
        int k = in.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        int[] freq = new int[n + 1];
        int distinctCount = 0;
        int l = 0;
        int maxLen = 0;

        for (int r = 0; r < n; r++) {
            if (freq[a[r]] == 0) {
                distinctCount++;
            }
            freq[a[r]]++;

            while (distinctCount > k) {
                freq[a[l]]--;
                if (freq[a[l]] == 0) {
                    distinctCount--;
                }
                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
        }

        out.println(maxLen);
    }
}
