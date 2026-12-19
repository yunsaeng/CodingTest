import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 20;
    public static int ans = 0;

    public static int m, n;
    public static int[] arr = new int[MAX_NUM];

    public static void simulate(int len, int idx, int cur) {
        if(len == m) {
            ans = Math.max(ans, cur);
            return;
        }

        for(int i = idx; i < n; i++) {
            simulate(len + 1, i + 1, cur ^ arr[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        for(int i = 0; i < n; i++) arr[i] = sc.nextInt();

        simulate(0, 0, 0);

        System.out.println(ans);
    }
}