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
        int m = in.nextInt();
        int k = in.nextInt();
        
        boolean[][] board = new boolean[n + 1][m + 1];
        int[] kx = new int[k];
        int[] ky = new int[k];
        
        for (int i = 0; i < k; i++) {
            kx[i] = in.nextInt();
            ky[i] = in.nextInt();
            board[kx[i]][ky[i]] = true;
        }
        
        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};
        
        boolean attacking = false;
        for (int i = 0; i < k; i++) {
            int x = kx[i];
            int y = ky[i];
            for (int j = 0; j < 8; j++) {
                int nx = x + dx[j];
                int ny = y + dy[j];
                if (nx >= 1 && nx <= n && ny >= 1 && ny <= m) {
                    if (board[nx][ny]) {
                        attacking = true;
                        break;
                    }
                }
            }
            if (attacking) break;
        }
        
        if (attacking) {
            out.println("YES");
        } else {
            out.println("NO");
        }
    }
}
