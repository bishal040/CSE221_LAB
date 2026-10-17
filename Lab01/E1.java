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
        String nStr = in.next();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        ArrayList<Integer> moveI = new ArrayList<>();
        ArrayList<Integer> moveJ = new ArrayList<>();

        // Adjacent elements at step 2 (0-based even indices: 0, 2, 4, ...)
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i + 2 < n; i += 2) {
                if (a[i] > a[i + 2]) {
                    int temp = a[i];
                    a[i] = a[i + 2];
                    a[i + 2] = temp;
                    moveI.add(i + 1);
                    moveJ.add(i + 3);
                    changed = true;
                }
            }
        }

        // Adjacent elements at step 2 (0-based odd indices: 1, 3, 5, ...)
        changed = true;
        while (changed) {
            changed = false;
            for (int i = 1; i + 2 < n; i += 2) {
                if (a[i] > a[i + 2]) {
                    int temp = a[i];
                    a[i] = a[i + 2];
                    a[i + 2] = temp;
                    moveI.add(i + 1);
                    moveJ.add(i + 3);
                    changed = true;
                }
            }
        }

        // Check if the array is non-decreasing
        boolean ordered = true;
        for (int i = 0; i < n - 1; i++) {
            if (a[i] > a[i + 1]) {
                ordered = false;
                break;
            }
        }

        if (!ordered) {
            out.println("NO");
        } else {
            out.println("YES");
            out.println(moveI.size());
            for (int k = 0; k < moveI.size(); k++) {
                out.println(moveI.get(k) + " " + moveJ.get(k));
            }
        }
    }
}
