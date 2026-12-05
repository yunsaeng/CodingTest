import java.util.Scanner;

public class Main {
    public static final int MAX_N = 50;
    public static final int MAX_M = 2500;
    public static final int ASCII = 128;

    public static int[] dx = new int[ASCII];
    public static int[] dy = new int[ASCII];
    public static char[] rev = new char[ASCII];
    static {
        dx['U'] = -1; dy['U'] = 0;
        dx['D'] =  1; dy['D'] = 0;
        dx['L'] =  0; dy['L'] = -1;
        dx['R'] =  0; dy['R'] = 1;
        rev['U'] = 'D'; rev['D'] = 'U';
        rev['L'] = 'R'; rev['R'] = 'L';
    }

    public static int n, m;
    public static int[] x = new int[MAX_M];
    public static int[] y = new int[MAX_M];
    public static char[] d = new char[MAX_M];
    public static boolean[] alive = new boolean[MAX_M];
    public static int[][] count = new int[MAX_N][MAX_N];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    public static void step() {
        // 1. 모든 구슬 동시 이동 (벽이면 방향만 반전, 제자리)
        for (int i = 0; i < m; i++) {
            if (!alive[i]) continue;
            int nx = x[i] + dx[d[i]];
            int ny = y[i] + dy[d[i]];
            if (!inRange(nx, ny)) {
                d[i] = rev[d[i]];
            } else {
                x[i] = nx;
                y[i] = ny;
            }
            count[x[i]][y[i]]++;
        }

        // 2. 한 칸에 2개 이상이면 모두 제거
        for (int i = 0; i < m; i++) {
            if (alive[i] && count[x[i]][y[i]] >= 2) alive[i] = false;
        }

        // 3. 카운트 초기화
        for (int i = 0; i < m; i++) {
            count[x[i]][y[i]] = 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            n = sc.nextInt();
            m = sc.nextInt();
            for (int i = 0; i < m; i++) {
                x[i] = sc.nextInt() - 1;
                y[i] = sc.nextInt() - 1;
                d[i] = sc.next().charAt(0);
                alive[i] = true;
            }

            for (int s = 0; s < 2 * n; s++) step();

            int ans = 0;
            for (int i = 0; i < m; i++) if (alive[i]) ans++;
            System.out.println(ans);
        }
    }
}