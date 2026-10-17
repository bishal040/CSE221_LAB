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

    static class Student {
        int id;
        int mark;

        Student(int id, int mark) {
            this.id = id;
            this.mark = mark;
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

        int[] ids = new int[n];
        for (int i = 0; i < n; i++) {
            ids[i] = in.nextInt();
        }

        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            marks[i] = in.nextInt();
        }

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new Student(ids[i], marks[i]);
        }

        int swapCount = 0;
        for (int i = 0; i < n; i++) {
            int best = i;
            for (int j = i + 1; j < n; j++) {
                if (students[j].mark > students[best].mark ||
                    (students[j].mark == students[best].mark && students[j].id < students[best].id)) {
                    best = j;
                }
            }
            if (best != i) {
                Student temp = students[i];
                students[i] = students[best];
                students[best] = temp;
                swapCount++;
            }
        }

        out.println("Minimum swaps: " + swapCount);
        for (int i = 0; i < n; i++) {
            out.println("ID: " + students[i].id + " Mark: " + students[i].mark);
        }
    }
}
