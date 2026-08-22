import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        StringTokenizer st = new StringTokenizer(line);
        int N = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(br.readLine());
        int x1 = Integer.parseInt(st.nextToken());
        int y1 = Integer.parseInt(st.nextToken());
        int x2 = Integer.parseInt(st.nextToken());
        int y2 = Integer.parseInt(st.nextToken());
        
        if (x1 == x2 && y1 == y2) {
            System.out.println(0);
            return;
        }

        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

        int[][] dist = new int[N + 1][N + 1];
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                dist[i][j] = -1;
            }
        }
        
        int maxQ = N * N + 5;
        int[] qx = new int[maxQ];
        int[] qy = new int[maxQ];
        int head = 0;
        int tail = 0;
        
        qx[tail] = x1;
        qy[tail] = y1;
        tail++;
        dist[x1][y1] = 0;

        while (head < tail) {
            int cx = qx[head];
            int cy = qy[head];
            head++;
            
            if (cx == x2 && cy == y2) {
                System.out.println(dist[cx][cy]);
                return;
            }

            for (int i = 0; i < 8; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if (nx >= 1 && nx <= N && ny >= 1 && ny <= N && dist[nx][ny] == -1) {
                    dist[nx][ny] = dist[cx][cy] + 1;
                    if (nx == x2 && ny == y2) {
                        System.out.println(dist[nx][ny]);
                        return;
                    }
                    qx[tail] = nx;
                    qy[tail] = ny;
                    tail++;
                }
            }
        }
        System.out.println(-1);
    }
}
