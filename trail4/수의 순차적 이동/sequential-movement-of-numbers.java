import java.util.Scanner;

public class Main {
    public static final int MAX_N = 20;
    public static final int[] dr = {-1, -1, 0, 1, 1, 1, 0, -1};
    public static final int[] dc = {0, 1, 1, 1, 0, -1, -1, -1};

    public static int n, m;
    public static int[][] grid = new int[MAX_N][MAX_N];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    // num이 적힌 칸의 위치를 반환
    public static int[] find(int num) {
        for (int r = 0; r < n; r++)
            for (int c = 0; c < n; c++)
                if (grid[r][c] == num) return new int[]{r, c};
        return null;
    }

    // (r, c) 칸의 숫자를 인접 8방향 중 최댓값 칸과 교환
    public static void move(int r, int c) {
        int mr = r, mc = c, max = Integer.MIN_VALUE;
        for (int d = 0; d < 8; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (!inRange(nr, nc)) continue;
            if (max < grid[nr][nc]) {
                mr = nr;
                mc = nc;
                max = grid[nr][nc];
            }
        }

        int temp = grid[r][c];
        grid[r][c] = grid[mr][mc];
        grid[mr][mc] = temp;
    }

    public static void simulate(int num) {
        int[] pos = find(num);
        move(pos[0], pos[1]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        for (int t = 0; t < m; t++) {
            for (int num = 1; num <= n * n; num++) {
                simulate(num);
            }
        }

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
    }
}