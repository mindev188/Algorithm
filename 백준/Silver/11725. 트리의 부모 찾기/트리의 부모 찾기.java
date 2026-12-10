import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        
        List<List<Integer>> graph = new ArrayList<>();
        
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int i = 0; i < n - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        
        int[] parent = new int[n + 1];
        
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        
        parent[1] = -1;
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            
            for (int next : graph.get(current)) {
                if (parent[next] != 0) {
                    continue;
                }
                
                parent[next] = current;
                queue.offer(next);
            }
        }
        
        StringBuilder answer = new StringBuilder();
        
        for (int i = 2; i <= n; i++) {
            answer.append(parent[i]).append('\n');
        }
        
        System.out.print(answer);
    }
}