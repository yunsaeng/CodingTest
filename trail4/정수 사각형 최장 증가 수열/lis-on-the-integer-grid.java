import java.util.Scanner;

public class Main {
    public static final int MAX_N = 500;

    public static int n;
    public static int[][] matrix = new int[MAX_N][MAX_N];
    public static int[][] dp = new int[MAX_N][MAX_N];

    public static int[] dx = {-1, 1, 0, 0};
    public static int[] dy = {0, 0, -1, 1};

    public static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }

    // (x, y)에서 출발해 밟을 수 있는 최대 칸 수
    public static int solve(int x, int y) {
        if (dp[x][y] != 0) return dp[x][y];

        dp[x][y] = 1;
        for (int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];
            if (inRange(nx, ny) && matrix[nx][ny] > matrix[x][y]) {
                dp[x][y] = Math.max(dp[x][y], solve(nx, ny) + 1);
            }
        }
        return dp[x][y];
    }

    public static void main(String[] args) throws Exception {
        Thread t = new Thread(null, () -> run(), "main", 1L << 28);
        t.start();
        t.join();
    }

    public static void run() {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ans = Math.max(ans, solve(i, j));
            }
        }

        System.out.println(ans);
    }
}