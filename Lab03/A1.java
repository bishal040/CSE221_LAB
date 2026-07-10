import java.io.*;
import java.util.*;

public class A1 {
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
        
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        long[] invCount = new long[1];
        int[] temp = new int[n];
        mergeAndCount(a, temp, 0, n - 1, invCount);

        out.println(invCount[0]);
        for (int i = 0; i < n; i++) {
            out.print(a[i] + (i == n - 1 ? "" : " "));
        }
        out.println();
    }

    static void mergeAndCount(int[] a, int[] temp, int left, int right, long[] invCount) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeAndCount(a, temp, left, mid, invCount);
        mergeAndCount(a, temp, mid + 1, right, invCount);

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
                // All remaining elements in the left half are greater than a[j]
                invCount[0] += (mid - i + 1);
            }
        }

        while (i <= mid) {
            temp[k++] = a[i++];
        }
        while (j <= right) {
            temp[k++] = a[j++];
        }

        for (int idx = left; idx <= right; idx++) {
            a[idx] = temp[idx];
        }
    }
}
