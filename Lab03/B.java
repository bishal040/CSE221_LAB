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
        solve(in, out);
        out.flush();
    }

    static void solve(Reader in, PrintWriter out) throws IOException {
        String nStr = in.next();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);
        
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextLong();
        }

        long[] count = new long[1];
        long[] temp = new long[n];
        mergeSortAndCount(a, temp, 0, n - 1, count);

        out.println(count[0]);
    }

    static void mergeSortAndCount(long[] a, long[] temp, int left, int right, long[] count) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortAndCount(a, temp, left, mid, count);
        mergeSortAndCount(a, temp, mid + 1, right, count);

        // Count pairs A[i] > A[j]^2 using Binary Search
        // Since the left half is sorted, we can binary search for each element in the right half
        for (int j = mid + 1; j <= right; j++) {
            long target = a[j] * a[j];
            int low = left;
            int high = mid;
            int firstIdx = mid + 1;

            while (low <= high) {
                int m = low + (high - low) / 2;
                if (a[m] > target) {
                    firstIdx = m;
                    high = m - 1; // Try to find an earlier index
                } else {
                    low = m + 1; // Need a larger value
                }
            }

            // All elements from firstIdx to mid are strictly greater than A[j]^2
            count[0] += (mid - firstIdx + 1);
        }

        // Standard merge step to maintain the sorted property for subsequent recursive calls
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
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
