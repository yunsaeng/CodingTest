import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static final int NEG = -1000000000;
    public static final int MAX_N = 1000;

    public static int n;
    public static int[] coin = new int[MAX_N + 1];
    public static int[][] dp = new int[4][MAX_N + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 1; i <= n; i++)
            coin[i] = sc.nextInt();

        for (int j = 0; j <= 3; j++)
            Arrays.fill(dp[j], NEG);
        dp[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= 3; j++) {
                if (j >= 1 && dp[j - 1][i - 1] > NEG)
                    dp[j][i] = Math.max(dp[j][i], dp[j - 1][i - 1] + coin[i]);
                if (i >= 2 && dp[j][i - 2] > NEG)
                    dp[j][i] = Math.max(dp[j][i], dp[j][i - 2] + coin[i]);
            }
        }

        int ans = 0;
        for (int j = 0; j <= 3; j++)
            ans = Math.max(ans, dp[j][n]);

        System.out.println(ans);
    }
}