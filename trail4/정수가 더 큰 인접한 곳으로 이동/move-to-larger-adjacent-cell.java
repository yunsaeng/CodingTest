import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;
    public static int[] dr = {-1, 1, 0, 0};
    public static int[] dc = {0, 0, -1, 1};

    public static int n, r, c;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        r = sc.nextInt() - 1;
        c = sc.nextInt() - 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        
        while(true) {
            System.out.print(grid[r][c] + " ");

            int mr = r, mc = c;

            for(int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if(nr < 0 || nr >= n || nc < 0 || nc >= n) continue;

                if(grid[nr][nc] > grid[mr][mc]) {
                    mr = nr;
                    mc = nc;
                    break;
                }
            }

            if(mr == r && mc == c) break;

            r = mr;
            c = mc;
        }
    }
}