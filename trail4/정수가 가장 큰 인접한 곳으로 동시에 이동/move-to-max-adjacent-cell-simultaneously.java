import java.util.Scanner;
public class Main {
    public static final int MAX_N = 20;
    public static final int MAX_T = 100;
    public static final int[] dr = {-1, 1, 0, 0};  // 상, 하, 좌, 우
    public static final int[] dc = {0, 0, -1, 1};

    public static int n, m, t;
    public static int[][] grid = new int[MAX_N][MAX_N];
    public static int[][] count = new int[MAX_N][MAX_N];
    public static int[][] nextCount = new int[MAX_N][MAX_N];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    public static void organize() {
        for(int r = 0; r < n; r++) {
            for(int c = 0; c < n; c++) {
                if(nextCount[r][c] >= 2) nextCount[r][c] = 0;
                count[r][c] = nextCount[r][c];
                nextCount[r][c] = 0;
            }
        }
    }

    public static void move(int r, int c) {
        int mr = r, mc = c, max = Integer.MIN_VALUE;
        for(int d = 0; d < 4; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if(!inRange(nr, nc)) continue;
            if(max < grid[nr][nc]) {
                mr = nr;
                mc = nc;
                max = grid[nr][nc];
            }
        }

        nextCount[mr][mc]++;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        t = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        for (int i = 0; i < m; i++) {
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            count[r][c] = 1;
        }
        
        for(int i = 0; i < t; i++) {
            for(int r = 0; r < n; r++) {
                for(int c = 0; c < n; c++) {
                    if(count[r][c] != 0) move(r, c);
                }
            }
            organize();
        }

        int ans = 0;
        for(int r = 0; r < n; r++) {
            for(int c = 0; c < n; c++) {
                if(count[r][c] != 0) ans++;
            }
        }
        System.out.println(ans);
    }
}