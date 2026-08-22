import java.util.Scanner;
import java.util.LinkedList;
import java.util.Queue;

public class C1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int N = sc.nextInt();
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        
        if (x1 == x2 && y1 == y2) {
            System.out.println(0);
            return;
        }

        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

        boolean[][] visited = new boolean[N + 1][N + 1];
        Queue<int[]> q = new LinkedList<>();
        
        q.add(new int[]{x1, y1, 0});
        visited[x1][y1] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int cx = curr[0];
            int cy = curr[1];
            int dist = curr[2];

            if (cx == x2 && cy == y2) {
                System.out.println(dist);
                return;
            }

            for (int i = 0; i < 8; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if (nx >= 1 && nx <= N && ny >= 1 && ny <= N && !visited[nx][ny]) {
                    if (nx == x2 && ny == y2) {
                        System.out.println(dist + 1);
                        return;
                    }
                    visited[nx][ny] = true;
                    q.add(new int[]{nx, ny, dist + 1});
                }
            }
        }
        System.out.println(-1);
        sc.close();
    }
}
