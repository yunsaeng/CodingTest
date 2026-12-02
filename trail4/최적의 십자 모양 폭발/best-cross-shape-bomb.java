import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 50;

    public static int n;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];
    public static int[][] work = new int[MAX_NUM][MAX_NUM];

    // 원본 격자를 작업용 격자로 복사
    public static void copyGrid() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                work[i][j] = grid[i][j];
    }

    // (r, c)를 중심으로 십자 모양으로 터뜨림. 범위는 칸에 적힌 수 - 1칸까지
    public static void bomb(int r, int c) {
        int len = work[r][c];   // 터뜨리는 도중 0이 되므로 먼저 저장
        for (int d = -(len - 1); d <= len - 1; d++) {
            if (r + d >= 0 && r + d < n) work[r + d][c] = 0;
            if (c + d >= 0 && c + d < n) work[r][c + d] = 0;
        }
    }

    // 중력: 열마다 0이 아닌 값을 아래로 모음 (제자리에서 처리)
    public static void applyGravity() {
        for (int c = 0; c < n; c++) {
            int idx = n - 1;
            for (int r = n - 1; r >= 0; r--) {
                if (work[r][c] == 0) continue;
                work[idx--][c] = work[r][c];
            }
            while (idx >= 0) work[idx--][c] = 0;   // 남은 윗칸은 0
        }
    }

    // 상하좌우로 인접하고 값이 같은 쌍의 수 (빈 칸은 제외)
    public static int getPairs() {
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (work[i][j] == 0) continue;
                if (i + 1 < n && work[i][j] == work[i + 1][j]) cnt++;
                if (j + 1 < n && work[i][j] == work[i][j + 1]) cnt++;
            }
        }
        return cnt;
    }

    // (r, c)를 중심으로 터뜨렸을 때의 쌍의 수
    public static int simulate(int r, int c) {
        copyGrid();
        bomb(r, c);
        applyGravity();
        return getPairs();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int ans = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                ans = Math.max(ans, simulate(i, j));

        System.out.println(ans);
    }
}