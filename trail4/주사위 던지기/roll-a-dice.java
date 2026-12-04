import java.util.Scanner;

public class Main {
    public static final int MAX_N = 100;
    public static final int MAX_M = 10000;
    public static final int TOP = 0, BOTTOM = 1, NORTH = 2, SOUTH = 3, EAST = 4, WEST = 5;
    // next[dir][i] = 굴린 뒤 i 위치에 올 값이 원래 있던 위치
    // 인덱스 순서: TOP, BOTTOM, NORTH, SOUTH, EAST, WEST
    public static final int[][] next = {
        {WEST, EAST, NORTH, SOUTH, TOP, BOTTOM},  // R
        {EAST, WEST, NORTH, SOUTH, BOTTOM, TOP},  // L
        {SOUTH, NORTH, TOP, BOTTOM, EAST, WEST},  // U
        {NORTH, SOUTH, BOTTOM, TOP, EAST, WEST},  // D
    };
    public static final int[] dr = {0, 0, -1, 1};
    public static final int[] dc = {1, -1, 0, 0};
    public static int[] dice = {1, 6, 5, 2, 3, 4};

    public static int n, m, r, c, ni;
    public static int[][] grid = new int[MAX_N][MAX_N];

    public static void roll(int dir) {
        int[] d = dice.clone();
        for (int i = 0; i < 6; i++) dice[i] = d[next[dir][i]];
    }

    public static boolean inRange(int nr, int nc) {
        return nr >= 0 && nr < n && nc >= 0 && nc < n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        r = sc.nextInt() - 1;
        c = sc.nextInt() - 1;

        grid[r][c] = dice[1];
        for (int i = 0; i < m; i++) {
            char direction = sc.next().charAt(0);

            if(direction == 'R') ni = 0;
            else if(direction == 'L') ni = 1;
            else if(direction == 'U') ni = 2;
            else ni = 3;

            int nr = r + dr[ni];
            int nc = c + dc[ni];
            if(!inRange(nr, nc)) continue;

            roll(ni);
            grid[nr][nc] = dice[1];
            r = nr;
            c = nc;
        }

        int ans = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                ans += grid[i][j];
            }
        }
        System.out.println(ans);
    }
}