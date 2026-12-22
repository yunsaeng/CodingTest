import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class Pair {
    int r, c;
    public Pair(int r, int c) {
        this.r = r;
        this.c = c;
    }
}

public class Main {
    public static final int MAX_N = 100;
    public static int n, k;

    public static final int[] dr = {-1, 0, 1, 0};
    public static final int[] dc = {0, 1, 0, -1};

    public static int[][] grid = new int[MAX_N][MAX_N];
    public static boolean[][] visited = new boolean[MAX_N][MAX_N];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    public static int bfs(int r, int c) {
        Queue<Pair> q = new ArrayDeque<>();
        q.add(new Pair(r, c));
        visited[r][c] = true;
        int cnt = 1;

        while(!q.isEmpty()) {
            Pair p = q.poll();
            int cr = p.r;
            int cc = p.c;

            for(int d = 0; d < 4; d++) {
                int nr = cr + dr[d];
                int nc = cc + dc[d];
                if(inRange(nr, nc) && grid[nr][nc] == 0 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    q.add(new Pair(nr, nc));
                    cnt++;
                }
            }
        }

        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int ans = 0;
        for (int i = 0; i < k; i++) {
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            if(!visited[r][c]) ans += bfs(r, c);
        }
        System.out.println(ans);
    }
}