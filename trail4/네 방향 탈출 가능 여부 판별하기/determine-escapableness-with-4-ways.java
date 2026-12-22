import java.util.*;
import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;
    public static int n, m;

    public static final int[] dr = {0, 1, 0, -1};
    public static final int[] dc = {1, 0, -1, 0};

    public static int[][] grid = new int[MAX_NUM][MAX_NUM];
    public static boolean[][] visited = new boolean[MAX_NUM][MAX_NUM];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < m
            && grid[r][c] == 1 && !visited[r][c];
    }

    public static boolean bfs(int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{r, c});
        visited[r][c] = true;

        while(!q.isEmpty()) {
            int[] pos = q.poll();
            int cr = pos[0];
            int cc = pos[1];

            if(cr == n - 1 && cc == m - 1) return true;

            
            for(int d = 0; d < 4; d++) {
                int nr = cr + dr[d];
                int nc = cc + dc[d];
                if(inRange(nr, nc)) { 
                    visited[nr][nc] = true;
                    q.add(new int[]{nr, nc}); 
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        System.out.println(bfs(0, 0) ? 1 : 0);
    }
}
