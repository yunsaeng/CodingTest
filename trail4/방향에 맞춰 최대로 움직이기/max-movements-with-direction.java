import java.util.Scanner;

public class Main {
    public static final int MAX_N = 4;
    public static final int[] dr = {0, -1, -1, 0, 1, 1, 1, 0, -1};
    public static final int[] dc = {0, 0, 1, 1, 1, 0, -1, -1, -1};
    public static int ans = 0;

    public static int n;
    public static int[][] num = new int[MAX_N][MAX_N];
    public static int[][] moveDir = new int[MAX_N][MAX_N];

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    public static void simulate(int r, int c, int moveCnt) {
        int dirIdx = moveDir[r][c];
        int cur = num[r][c];

        while(true) {
            r += dr[dirIdx];
            c += dc[dirIdx];

            if(!inRange(r, c)) break;
            if(num[r][c] < cur) continue;

            simulate(r, c, moveCnt + 1);
        }

        ans = Math.max(ans, moveCnt);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                num[i][j] = sc.nextInt();
            }
        }
    
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                moveDir[i][j] = sc.nextInt();
            }
        }

        int r = sc.nextInt() - 1;
        int c = sc.nextInt() - 1;
        simulate(r, c, 0);
        System.out.println(ans);
    }
}