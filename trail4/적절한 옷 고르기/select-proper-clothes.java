import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static final int MAX = 200;
    public static final int NEG = -1;

    public static int n, m;
    public static int[] s = new int[MAX];
    public static int[] e = new int[MAX];
    public static int[] v = new int[MAX];
    public static int[][] dp = new int[MAX][MAX];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        for (int i = 0; i < n; i++) {
            s[i] = sc.nextInt() - 1;
            e[i] = sc.nextInt() - 1;
            v[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) Arrays.fill(dp[i], NEG);
        for (int i = 0; i < n; i++) {
            if (s[i] == 0) dp[i][0] = 0;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i < s[j] || i > e[j]) continue;
                for (int k = 0; k < n; k++) {
                    if (dp[k][i - 1] == NEG) continue;
                    dp[j][i] = Math.max(dp[j][i], dp[k][i - 1] + Math.abs(v[j] - v[k]));
                }
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) ans = Math.max(ans, dp[i][m - 1]);
        System.out.println(ans);
    }
}