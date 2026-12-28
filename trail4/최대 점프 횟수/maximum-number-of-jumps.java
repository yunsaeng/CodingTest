import java.util.*;

public class Main {
    public static final int MAX_N = 1000;

    public static int n;
    public static int[] arr = new int[MAX_N];
    public static int[] dp = new int[MAX_N];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        
        int ans = 0;
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for(int i = 0; i < n; i++) {
            if (dp[i] == -1) continue;
            for(int j = i + 1; j <= Math.min(i + arr[i], n - 1); j++) {
                dp[j] = Math.max(dp[j], dp[i] + 1);
            }
            ans = Math.max(ans, dp[i]);
        }

        System.out.println(ans);
    }
}