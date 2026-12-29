import java.util.Scanner;

public class Main {
    public static final int MAX_N = 100;
    public static final int MAX_M = 10000;
    public static final int INF = Integer.MAX_VALUE;

    public static int n, m;
    public static int[] coin = new int[MAX_N];
    public static int[] dp = new int[MAX_M + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        for (int i = 0; i < n; i++) coin[i] = sc.nextInt();

        for (int i = 1; i <= m; i++) dp[i] = INF;
        dp[0] = 0;

        for (int i = 1; i <= m; i++) {
            for (int k = 0; k < n; k++) {
                int j = coin[k];
                if (i - j < 0 || dp[i - j] == INF) continue;
                dp[i] = Math.min(dp[i], dp[i - j] + 1);
            }
        }

        System.out.println(dp[m] == INF ? -1 : dp[m]);
    }
}
