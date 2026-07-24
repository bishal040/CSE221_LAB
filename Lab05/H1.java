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
        int r = in.nextInt();
        int c = in.nextInt();
        
        char[][] grid = new char[r][c];
        for (int i = 0; i < r; i++) {
            String row = in.next();
            grid[i] = row.toCharArray();
        }
        
        boolean[][] visited = new boolean[r][c];
        int maxDiamonds = 0;
        
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] != '#' && !visited[i][j]) {
                    int diamonds = 0;
                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[]{i, j});
                    visited[i][j] = true;
                    
                    while (!q.isEmpty()) {
                        int[] curr = q.poll();
                        int currR = curr[0];
                        int currC = curr[1];
                        
                        if (grid[currR][currC] == 'D') {
                            diamonds++;
                        }
                        
                        for (int k = 0; k < 4; k++) {
                            int nr = currR + dr[k];
                            int nc = currC + dc[k];
                            
                            if (nr >= 0 && nr < r && nc >= 0 && nc < c) {
                                if (grid[nr][nc] != '#' && !visited[nr][nc]) {
                                    visited[nr][nc] = true;
                                    q.add(new int[]{nr, nc});
                                }
                            }
                        }
                    }
                    
                    maxDiamonds = Math.max(maxDiamonds, diamonds);
                }
            }
        }
        
        out.println(maxDiamonds);
    }
}
