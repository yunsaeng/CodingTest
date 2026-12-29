import java.util.Scanner;

public class Main {
    public static final int MAX_N = 1000;
    public static final int MOD = 10007;
    public static final int[] arr = {1, 2, 5};

    public static int n;
    public static int[] dp = new int[MAX_N + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j : arr) {
                if (i - j < 0) continue;
                dp[i] = (dp[i] + dp[i - j]) % MOD;
            }
        }
        System.out.println(dp[n]);
    }
}
