import java.util.Scanner;

public class Main {
    public static final int MAX_LEN = 1000;

    public static int[][] dp = new int[MAX_LEN + 1][MAX_LEN + 1];
    public static String str1, str2;
    public static int str1Len, str2Len;

    public static void initialize() {
        dp[0][0] = 0;

        for(int i = 1; i <= str1Len; i++)
            dp[i][0] = i;

        for(int j = 1; j <= str2Len; j++)
            dp[0][j] = j;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        str1 = sc.next();
        str2 = sc.next();

        str1Len = (int) str1.length();
        str2Len = (int) str2.length();

        str1 = "#" + str1;
        str2 = "#" + str2;

        initialize();

        for(int i = 1; i <= str1Len; i++){
            for(int j = 1; j <= str2Len; j++){
                if(str1.charAt(i) == str2.charAt(j))
                    dp[i][j] = dp[i-1][j-1];
                else
                    dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1]) + 1;
            }
        }

        System.out.println(dp[str1Len][str2Len]);
    }
}
