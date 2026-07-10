import java.io.*;
import java.util.*;

public class D1 {
    static final long MOD = 1000000007;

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
        long a00 = in.nextLong();
        long a01 = in.nextLong();
        long a10 = in.nextLong();
        long a11 = in.nextLong();

        long exp = in.nextLong();

        // Identity Matrix
        long r00 = 1, r01 = 0, r10 = 0, r11 = 1;
        long b00 = a00, b01 = a01, b10 = a10, b11 = a11;

        // Fast Matrix Exponentiation without creating ANY objects
        while (exp > 0) {
            if ((exp & 1) != 0) {
                long n00 = (r00 * b00 + r01 * b10) % MOD;
                long n01 = (r00 * b01 + r01 * b11) % MOD;
                long n10 = (r10 * b00 + r11 * b10) % MOD;
                long n11 = (r10 * b01 + r11 * b11) % MOD;
                r00 = n00; r01 = n01; r10 = n10; r11 = n11;
            }
            long n00 = (b00 * b00 + b01 * b10) % MOD;
            long n01 = (b00 * b01 + b01 * b11) % MOD;
            long n10 = (b10 * b00 + b11 * b10) % MOD;
            long n11 = (b10 * b01 + b11 * b11) % MOD;
            b00 = n00; b01 = n01; b10 = n10; b11 = n11;
            exp >>= 1;
        }

        out.print(r00); out.print(' '); out.println(r01);
        out.print(r10); out.print(' '); out.println(r11);
    }
}
