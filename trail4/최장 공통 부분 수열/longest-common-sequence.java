import java.util.Scanner;

public class Main {
    public static final int MAX = 1000;

    public static int n, m;
    public static char[] A = new char[MAX];
    public static char[] B = new char[MAX];
    public static int[][] dp = new int[MAX + 1][MAX + 1];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        A = sc.next().toCharArray();
        B = sc.next().toCharArray();

        n = A.length;
        m = B.length;
        
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= m; j++) {
                if(A[i - 1] == B[j - 1]) dp[i][j] = dp[i - 1][j - 1] + 1;
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        System.out.println(dp[n][m]);
    }
}