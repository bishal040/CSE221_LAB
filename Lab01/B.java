import java.io.*;
import java.util.*;

public class B {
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

        if (first.equals("calculate")) {
            long a = in.nextLong();
            String op = in.next();
            int b = in.nextInt();
            compute(a, op, b, out);
        } else {
            int t = Integer.parseInt(first);
            while (t-- > 0) {
                in.next(); // read "calculate"
                long a = in.nextLong();
                String op = in.next();
                int b = in.nextInt();
                compute(a, op, b, out);
            }
        }
        out.flush();
    }

    static void compute(long a, String op, int b, PrintWriter out) {
        if (op.equals("+")) {
            out.println(a + b);
        } else if (op.equals("-")) {
            out.println(a - b);
        } else if (op.equals("*")) {
            out.println(a * b);
        } else if (op.equals("/")) {
            out.println((double) a / b);
        } else if (op.equals("%")) {
            out.println(a % b);
        } else if (op.equals("&")) {
            out.println(a & b);
        } else if (op.equals("|")) {
            out.println(a | b);
        } else if (op.equals("^")) {
            out.println(a ^ b);
        } else if (op.equals("<<")) {
            out.println(a << b);
        } else if (op.equals(">>")) {
            out.println(a >> b);
        }
    }
}
