import java.util.Scanner;

public class Main {
    public static final int MAX_N = 9;

    public static int n, ans = 0;
    public static int[][] grid = new int[MAX_N][MAX_N];
    public static boolean[] usedCol = new boolean[MAX_N];

    public static void findMaxSum(int row, int sum) {
        if(row == n) {
            ans = Math.max(ans, sum);
            return;
        }

        for(int c = 0; c < n; c++) {
            if(usedCol[c]) continue;

            usedCol[c] = true;
            findMaxSum(row + 1, sum + grid[row][c]);
            usedCol[c] = false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for(int r = 0; r < n; r++)
            for(int c = 0; c < n; c++)
                grid[r][c] = sc.nextInt();

        findMaxSum(0, 0);
        System.out.println(ans);
    }
}
