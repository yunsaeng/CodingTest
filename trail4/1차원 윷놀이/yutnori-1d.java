import java.util.Scanner;

public class Main {
    public static final int MAX_N = 12;
    public static final int MAX_M = 100;
    public static final int MAX_K = 4;

    public static int ans = 0;
    public static int n, m, k;
    public static int[] nums = new int[MAX_N];
    public static int[] pos = new int[MAX_K];

    public static int count() {
        int cnt = 0;
        for(int i = 0; i < k; i++) {
            if(pos[i] >= m - 1) cnt++;
        }
        return cnt;
    }

    public static void simulate(int order) {
        if(order == n) {
            ans = Math.max(ans, count());
            return;
        }

        for(int i = 0; i < k; i++) {
            pos[i] += nums[order];
            simulate(order + 1);
            pos[i] -= nums[order];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        k = sc.nextInt();
        for (int i = 0; i < n; i++) nums[i] = sc.nextInt();
        
        simulate(0);
        System.out.println(ans);
    }
}