import java.io.*;
import java.util.*;

public class H1 {
    static class Train {
        String name;
        String time;
        int originalIndex;
        String line;

        Train(String name, String time, int originalIndex, String line) {
            this.name = name;
            this.time = time;
            this.originalIndex = originalIndex;
            this.line = line;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        while (t-- > 0) {
            solve(br, out);
        }
        out.flush();
    }

    static void solve(BufferedReader br, PrintWriter out) throws IOException {
        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) return;
        int n = Integer.parseInt(line.trim());

        List<Train> trains = new ArrayList<>();
        int count = 0;
        while (count < n) {
            line = br.readLine();
            if (line == null) break;
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s+");
            String name = parts[0];
            String time = parts[parts.length - 1];
            trains.add(new Train(name, time, count, line));
            count++;
        }

        trains.sort((a, b) -> {
            int cmpName = a.name.compareTo(b.name);
            if (cmpName != 0) return cmpName;
            int cmpTime = b.time.compareTo(a.time);
            if (cmpTime != 0) return cmpTime;
            return Integer.compare(a.originalIndex, b.originalIndex);
        });

        for (Train train : trains) {
            out.println(train.line);
        }
    }
}
