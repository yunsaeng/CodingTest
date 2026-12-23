import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class Tuple {
    int r, c, step;
    public Tuple(int r, int c, int step) {
        this.r = r;
        this.c = c;
        this.step = step;
    }
}

public class Main {
    public static final int MAX_NUM = 100;
    public static final int[] dr = {-1, 0, 1, 0};
    public static final int[] dc = {0, 1, 0, -1};

    public static int n, m;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];
    public static boolean[][] visited = new boolean[MAX_NUM][MAX_NUM];
    public static Queue<Tuple> q = new ArrayDeque<>();

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < m;
    }

    public static int bfs() {
        q.add(new Tuple(0, 0, 0));
        visited[0][0] = true;

        while(!q.isEmpty()) {
            Tuple tp = q.poll();
            int r = tp.r;
            int c = tp.c;
            int step = tp.step;

            if(r == n - 1 && c == m - 1) return step;

            for(int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];
                if(inRange(nr, nc) && grid[nr][nc] == 1 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    q.add(new Tuple(nr, nc, step + 1));
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();
        
        System.out.println(bfs());
    }
}