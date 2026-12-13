import java.util.Scanner;

public class Main {
    public static int n, k;

    public static void dfs(int cur, String ans) {
        if(cur == n) {
            System.out.println(ans);
            return;
        }

        for(int i = 1; i <= k; i++) {
            dfs(cur + 1, ans + String.valueOf(i) + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        k = sc.nextInt();
        n = sc.nextInt();
        
        dfs(0, "");
    }
}