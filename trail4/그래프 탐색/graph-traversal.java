import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static final int MAX_N = 1000;

    public static int n, m, ans = 0;
    public static ArrayList<Integer>[] graph = new ArrayList[MAX_N];
    public static boolean[] visited = new boolean[MAX_N];

    public static void dfs(int u) {
        if(visited[u]) return;
        visited[u] = true;
        ans++;

        for(int v : graph[u]) dfs(v);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt() - 1;
            int v = sc.nextInt() - 1;
            graph[u].add(v);
            graph[v].add(u);
        }
        
        dfs(0);
        System.out.println(ans - 1);
    }
}