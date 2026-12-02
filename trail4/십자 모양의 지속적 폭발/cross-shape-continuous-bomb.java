import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 200;

    public static int n, m;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];
    public static int[][] temp = new int[MAX_NUM][MAX_NUM];

    // c열에서 폭탄이 떨어져 처음 만나는 칸의 행. 없으면 -1
    public static int findRow(int c) {
        for (int r = 0; r < n; r++)
            if (grid[r][c] != 0) return r;
        return -1;
    }

    // (r, c)를 중심으로 상하좌우 grid[r][c] - 1칸까지 터뜨림
    public static void bomb(int r, int c) {
        int len = grid[r][c];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if ((i == r || j == c) && Math.abs(i - r) + Math.abs(j - c) < len)
                    grid[i][j] = 0;
    }

    // 중력: 열마다 0이 아닌 값을 아래로 모음
    public static void applyGravity() {
        for (int c = 0; c < n; c++) {
            int idx = n - 1;
            for (int r = n - 1; r >= 0; r--) {
                if (grid[r][c] == 0) continue;
                temp[idx--][c] = grid[r][c];
            }
            // 남은 윗칸은 0으로 채움 (이전 값이 남지 않게)
            while (idx >= 0) temp[idx--][c] = 0;
        }

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = temp[i][j];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        for (int i = 0; i < m; i++) {
            int c = sc.nextInt() - 1;
            int r = findRow(c);
            if (r == -1) continue;   // 열이 비어 있으면 아무 일도 없음

            bomb(r, c);
            applyGravity();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(grid[i][j] + " ");
            System.out.println();
        }
    }
}