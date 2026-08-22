import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class F {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        StringTokenizer st = new StringTokenizer(line);
        int start = Integer.parseInt(st.nextToken());
        int target = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        
        boolean[] forbidden = new boolean[10000];
        for (int i = 0; i < n; i++) {
            forbidden[Integer.parseInt(br.readLine().trim())] = true;
        }
        
        if (forbidden[start]) {
            System.out.println(-1);
            return;
        }
        
        int[] dist = new int[10000];
        for (int i = 0; i < 10000; i++) {
            dist[i] = -1;
        }
        
        int[] q = new int[10005];
        int head = 0, tail = 0;
        
        q[tail++] = start;
        dist[start] = 0;
        
        int[] pow10 = {1000, 100, 10, 1};
        
        while (head < tail) {
            int u = q[head++];
            if (u == target) {
                System.out.println(dist[u]);
                return;
            }
            
            for (int i = 0; i < 4; i++) {
                int p = pow10[i];
                int digit = (u / p) % 10;
                
                int vUp = u + ((digit == 9) ? -9 * p : p);
                if (!forbidden[vUp] && dist[vUp] == -1) {
                    dist[vUp] = dist[u] + 1;
                    q[tail++] = vUp;
                }
                
                int vDown = u + ((digit == 0) ? 9 * p : -p);
                if (!forbidden[vDown] && dist[vDown] == -1) {
                    dist[vDown] = dist[u] + 1;
                    q[tail++] = vDown;
                }
            }
        }
        System.out.println(-1);
    }
}
