import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.PriorityQueue;

public class I1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int n = Integer.parseInt(line.trim());

        String[] words = new String[n];
        boolean[] present = new boolean[26];
        int uniqueCount = 0;

        for (int i = 0; i < n; i++) {
            words[i] = br.readLine().trim();
            for (int j = 0; j < words[i].length(); j++) {
                int c = words[i].charAt(j) - 'a';
                if (!present[c]) {
                    present[c] = true;
                    uniqueCount++;
                }
            }
        }

        boolean[][] adj = new boolean[26][26];
        int[] inDegree = new int[26];

        for (int i = 0; i < n - 1; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];
            int len = Math.min(w1.length(), w2.length());
            boolean diff = false;
            for (int j = 0; j < len; j++) {
                if (w1.charAt(j) != w2.charAt(j)) {
                    int u = w1.charAt(j) - 'a';
                    int v = w2.charAt(j) - 'a';
                    if (!adj[u][v]) {
                        adj[u][v] = true;
                        inDegree[v]++;
                    }
                    diff = true;
                    break;
                }
            }
            if (!diff && w1.length() > w2.length()) {
                System.out.println("-1");
                return;
            }
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < 26; i++) {
            if (present[i] && inDegree[i] == 0) {
                pq.add(i);
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int u = pq.poll();
            sb.append((char) (u + 'a'));

            for (int v = 0; v < 26; v++) {
                if (adj[u][v]) {
                    inDegree[v]--;
                    if (inDegree[v] == 0) {
                        pq.add(v);
                    }
                }
            }
        }

        if (sb.length() == uniqueCount) {
            System.out.println(sb.toString());
        } else {
            System.out.println("-1");
        }
    }
}
