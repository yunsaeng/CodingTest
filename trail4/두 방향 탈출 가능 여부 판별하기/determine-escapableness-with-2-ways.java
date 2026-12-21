import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;
    public static int n, m;

    public static final int[] dr = {0, 1};
    public static final int[] dc = {1, 0};

    public static int[][] grid = new int[MAX_NUM][MAX_NUM];
    public static boolean[][] visited = new boolean[MAX_NUM][MAX_NUM];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < m
            && grid[r][c] == 1 && !visited[r][c];
    }

    public static boolean dfs(int r, int c) {
        if (r == n - 1 && c == m - 1) return true;

        for (int d = 0; d < 2; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (!inRange(nr, nc)) continue;
            visited[nr][nc] = true;
            if (dfs(nr, nc)) return true;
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

        visited[0][0] = true;
        System.out.println(dfs(0, 0) ? 1 : 0);
    }
}
