import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n, m, k;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        k = sc.nextInt() - 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int mr = Integer.MAX_VALUE;
        for(int c = k; c < k + m; c++) {
            int r = 0;
            for(; r < n; r++) {
                if(grid[r][c] == 1) break;
            }
            mr = Math.min(mr, r - 1);
        }

        for(int c = k; c < k + m; c++) grid[mr][c] = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}