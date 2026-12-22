import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        final int MAX = 100_001;
        int[] time = new int[MAX];
        Arrays.fill(time, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        time[n] = 0;
        queue.offer(n);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            if (current == k) break;

            for (int next : new int[]{current + 1, current - 1, current * 2}) {
                if (next >= 0 && next < MAX && time[next] == -1) {
                    time[next] = time[current] + 1;
                    queue.offer(next);
                }
            }
        }

        System.out.println(time[k]);
    }
}
