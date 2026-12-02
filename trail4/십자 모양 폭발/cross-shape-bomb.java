import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 200;

    public static int n;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];

    public static void bomb(int r, int c) {
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int len = grid[r][c];
        for(int d = 0; d < 4; d++) {
            for(int l = 0; l < len; l++) {
                int nr = r + (l * dr[d]);
                int nc = c + (l * dc[d]);
                if(nr < 0 || nr >= n || nc < 0 || nc >= n) break;
                grid[nr][nc] = 0;
            }
        }
    }

    public static void organize() {
        int[][] temp = new int[MAX_NUM][MAX_NUM];

        for(int c = 0; c < n; c++) {
            int idx = n - 1;
            for(int r = n - 1; r >= 0; r--) {
                if(grid[r][c] == 0) continue;
                temp[idx--][c] = grid[r][c];
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                grid[i][j] = temp[i][j];
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int r = sc.nextInt() - 1;
        int c = sc.nextInt() - 1;
        
        bomb(r, c);
        organize();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}