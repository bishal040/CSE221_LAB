import java.io.*;
import java.util.*;

public class H1 {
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
        
        int[] inOrder = new int[n];
        for (int i = 0; i < n; i++) {
            inOrder[i] = in.nextInt();
        }
        
        int[] postOrder = new int[n];
        for (int i = 0; i < n; i++) {
            postOrder[i] = in.nextInt();
        }

        getPreOrder(inOrder, postOrder, 0, n - 1, 0, n - 1, out);
        out.println();
    }

    static void getPreOrder(int[] in, int[] post, int inStart, int inEnd, int postStart, int postEnd, PrintWriter out) {
        if (inStart > inEnd) return;
        int root = post[postEnd];
        int rootIndex = -1;
        for (int i = inStart; i <= inEnd; i++) {
            if (in[i] == root) {
                rootIndex = i;
                break;
            }
        }
        int leftSize = rootIndex - inStart;
        out.print(root + " ");
        getPreOrder(in, post, inStart, rootIndex - 1, postStart, postStart + leftSize - 1, out);
        getPreOrder(in, post, rootIndex + 1, inEnd, postStart + leftSize, postEnd - 1, out);
    }
}
