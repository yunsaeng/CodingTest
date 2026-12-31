import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static final int MAX = 1000;

    public static int n;
    public static int[][] data = new int[3][MAX + 1];
    public static int[][] dp = new int[3][MAX + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            data[0][i] = sc.nextInt();
            data[1][i] = sc.nextInt();
            data[2][i] = sc.nextInt();
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < 3; j++) {
                for(int k = 0; k < 3; k++) {
                    if(j == k) continue;
                    dp[j][i] = Math.max(dp[j][i], dp[k][i - 1] + data[j][i]);
                }
            }
        }

        int ans = Math.max(dp[0][n], Math.max(dp[1][n], dp[2][n]));
        System.out.println(ans);
    }
}