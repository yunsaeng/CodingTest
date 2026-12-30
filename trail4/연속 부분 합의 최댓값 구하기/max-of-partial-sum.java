import java.util.Scanner;

public class Main {
    public static final int MAX_N = 100000;

    public static int n;
    public static int[] a = new int[MAX_N];
    public static int[] dp = new int[MAX_N];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for(int i = 0; i < n; i++) a[i] = sc.nextInt();
        dp[0] = a[0];

        int ans = dp[0];
        for (int i = 1; i < n; i++) {
            dp[i] = Math.max(dp[i - 1] + a[i], a[i]);
            ans = Math.max(ans, dp[i]);
        }
        System.out.println(ans);
    }
}
