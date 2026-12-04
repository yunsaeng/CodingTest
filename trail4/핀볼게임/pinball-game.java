import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;
    public static final int[] dr = {-1, 0, 1, 0};
    public static final int[] dc = {0, 1, 0, -1};

    public static int n;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    public static int getTime(int r, int c, int d) {
        int time = 1;
        while(inRange(r, c)) {
            if (grid[r][c] == 1) d ^= 1;      // '/' : 0↔1, 2↔3
            else if (grid[r][c] == 2) d = 3 - d;  // '\' : 0↔3, 1↔2

            r += dr[d];
            c += dc[d];
            time++;
        }
        return time;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        int ans = Integer.MIN_VALUE;
        for(int c = 0; c < n; c++) ans = Math.max(ans, Math.max(getTime(0, c, 2), getTime(n - 1, c, 0)));
        for(int r = 0; r < n; r++) ans = Math.max(ans, Math.max(getTime(r, 0, 1), getTime(r, n - 1, 3)));
        System.out.println(ans);
    }
}