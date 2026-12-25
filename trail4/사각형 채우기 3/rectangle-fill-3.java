import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 1000;
    public static final long MOD = 1000000007L;

    public static int n;
    public static long[] dp = new long[MAX_NUM + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        dp[0] = 1;
        dp[1] = 2;
        dp[2] = 7;

        long sum = dp[0];
        for(int i = 3; i <= n; i++) {
            dp[i] = (dp[i - 1] * 2 + dp[i - 2] * 3 + sum * 2) % MOD;
            sum = (sum + dp[i - 2]) % MOD;
        }
        
        System.out.println(dp[n]);
    }
}
