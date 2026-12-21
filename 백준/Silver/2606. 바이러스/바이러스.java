import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // 컴퓨터 수와 연결된 쌍의 수
        int n = Integer.parseInt(br.readLine().trim());
        int edges = Integer.parseInt(br.readLine().trim());
        
        // graph.get(i): i번 컴퓨터와 연결된 컴퓨터들
        List<List<Integer>> graph = new ArrayList<>();
        
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int i = 0; i < edges; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        
        boolean[] visited = new boolean[n + 1];
        
        Queue<Integer> queue = new ArrayDeque<>();
        
        visited[1] = true;
        queue.offer(1);
        
        int count = 0;
         while (!queue.isEmpty()) {
             int current = queue.poll();
             
             for (int next : graph.get(current)) {
                 if (visited[next]) {
                     continue;
                 }
                 
                 visited[next] = true;
                 queue.offer(next);
                 count++;
             }
         }
        
        System.out.println(count);
    }
}