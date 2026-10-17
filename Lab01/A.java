import java.io.*;
import java.util.*;

public class A {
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

        String first = in.next();
        if (first == null) return;
        String second = in.next();

        if (second == null) {
            long n = Long.parseLong(first);
            if (n % 2 == 0) {
                out.println(n + " is an Even number.");
            } else {
                out.println(n + " is an Odd number.");
            }
        } else {
            int t = Integer.parseInt(first);
            long n = Long.parseLong(second);
            if (n % 2 == 0) {
                out.println(n + " is an Even number.");
            } else {
                out.println(n + " is an Odd number.");
            }
            for (int i = 1; i < t; i++) {
                n = in.nextLong();
                if (n % 2 == 0) {
                    out.println(n + " is an Even number.");
                } else {
                    out.println(n + " is an Odd number.");
                }
            }
        }
        out.flush();
    }
}
