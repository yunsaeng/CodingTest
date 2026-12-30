import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static final int NEG = -1000000000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        // dp[i][j]: a의 카드 i장, b의 카드 j장을 버린 상태에서 남우의 최대 점수
        int[][] dp = new int[n + 1][n + 1];
        for (int[] row : dp)
            Arrays.fill(row, NEG);
        dp[0][0] = 0;

        int ans = 0;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                if (dp[i][j] == NEG) continue;
                if (i == n || j == n) {
                    ans = Math.max(ans, dp[i][j]);
                    continue;
                }
                // 둘 다 버리기 (같을 때도 포함)
                dp[i + 1][j + 1] = Math.max(dp[i + 1][j + 1], dp[i][j]);
                if (b[j] < a[i]) {
                    // 남우 카드가 더 작음: 남우가 점수를 얻고 남우 카드 버림
                    dp[i][j + 1] = Math.max(dp[i][j + 1], dp[i][j] + b[j]);
                } else if (b[j] > a[i]) {
                    // 상대 카드가 더 작음: 상대 카드 버림
                    dp[i + 1][j] = Math.max(dp[i + 1][j], dp[i][j]);
                }
            }
        }

        System.out.println(ans);
    }
}