import java.util.Scanner;

public class Main {
    public static final int MAX = 1000;
    public static final int MOD = 1000000007;

    public static int n;
    public static int[][] dp = new int[MAX + 1][MAX + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        for (int i = 1; i <= 9; i++) {
            dp[i][1] = 1;
        }

        for (int i = 2; i <= n; i++) {
            for(int j = 0; j <= 9; j++) {
                if(j - 1 >= 0) dp[j][i] = (dp[j][i] + dp[j - 1][i - 1]) % MOD;
                if(j + 1 <= 9) dp[j][i] = (dp[j][i] + dp[j + 1][i - 1]) % MOD;
            }
        }

        int ans = 0;
        for (int i = 0; i <= 9; i++) ans = (ans + dp[i][n]) % MOD;
        System.out.println(ans);
    }
}