import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 1000;

    public static int n;
    public static int[] dp = new int[MAX_NUM + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        dp[0] = 1;
        dp[1] = 1;

        for(int i = 2; i <= n; i++)
            dp[i] = (dp[i - 1] + dp[i - 2]) % 10007;
        
        System.out.println(dp[n]);
    }
}
