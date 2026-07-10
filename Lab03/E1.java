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
        long a = in.nextLong();
        long n = in.nextLong();
        long m = in.nextLong();

        long[] ans = sumAndPower(a, n, m);
        out.println(ans[0]);
    }

    // Returns an array of 2 elements: [Sum, Power] modulo m
    static long[] sumAndPower(long a, long n, long m) {
        if (n == 0) return new long[]{0, 1 % m};
        if (n == 1) return new long[]{a % m, a % m};
        
        long[] half = sumAndPower(a, n / 2, m);
        long halfSum = half[0];
        long halfPow = half[1];
        
        long fullPow = (halfPow * halfPow) % m;
        long fullSum = (halfSum + (halfSum * halfPow) % m) % m;
        
        if (n % 2 == 0) {
            return new long[]{fullSum, fullPow};
        } else {
            long oddSum = (a % m + ((a % m) * fullSum) % m) % m;
            long oddPow = (fullPow * (a % m)) % m;
            return new long[]{oddSum, oddPow};
        }
    }
}
