import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n, m, k;
    public static int[][] bombs = new int[MAX_NUM][MAX_NUM];
    public static int[][] temp = new int[MAX_NUM][MAX_NUM];
    public static boolean[][] explode = new boolean[MAX_NUM][MAX_NUM];

    // 이번 턴에 터질 모든 폭탄을 표시 (같은 열에서 M개 이상 연속). 하나라도 있으면 true
    public static boolean markRuns() {
        boolean any = false;
        for (int c = 0; c < n; c++) {
            int i = 0;
            while (i < n) {
                if (bombs[i][c] == 0) { i++; continue; }   // 빈 칸은 묶음이 아님

                int j = i;
                while (j + 1 < n && bombs[j + 1][c] == bombs[i][c]) j++;

                if (j - i + 1 >= m) {
                    for (int r = i; r <= j; r++) explode[r][c] = true;
                    any = true;
                }
                i = j + 1;
            }
        }
        return any;
    }

    // 표시된 폭탄을 모두 없앰
    public static void removeMarked() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (explode[i][j]) {
                    bombs[i][j] = 0;
                    explode[i][j] = false;   // 다음 턴을 위해 표시 해제
                }
    }

    // 중력: 열마다 폭탄을 아래로 모음
    public static void applyGravity() {
        for (int c = 0; c < n; c++) {
            int idx = n - 1;
            for (int r = n - 1; r >= 0; r--) {
                if (bombs[r][c] == 0) continue;
                temp[idx--][c] = bombs[r][c];
            }
            while (idx >= 0) temp[idx--][c] = 0;   // 남은 윗칸은 0
        }

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                bombs[i][j] = temp[i][j];
    }

    // 시계방향으로 90도 회전
    public static void rotate() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                temp[i][j] = bombs[n - j - 1][i];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                bombs[i][j] = temp[i][j];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        k = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                bombs[i][j] = sc.nextInt();

        for (int t = 0; t <= k; t++) {
            // 더 이상 터질 폭탄이 없을 때까지 터뜨리고 내리기
            while (markRuns()) {
                removeMarked();
                applyGravity();
            }

            // 시계방향 90도 회전 후 다시 내리기
            rotate();
            applyGravity();
        }

        int ans = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (bombs[i][j] != 0) ans++;

        System.out.println(ans);
    }
}