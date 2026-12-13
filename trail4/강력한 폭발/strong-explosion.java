import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 20;

    public static int n;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];   // 각 칸이 몇 번 초토화됐는지
    public static ArrayList<ArrayList<Integer>> coords = new ArrayList<>();   // 폭탄 위치 {행, 열}
    public static int ans = 0;

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    // 공통 함수: (r, c)에서 dr, dc 방향의 칸들에 oper가 '+'면 +1, 아니면 -1
    public static void bomb(int r, int c, char oper, int[] dr, int[] dc) {
        for(int d = 0; d < dr.length; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if(!inRange(nr, nc)) continue;

            if(oper == '+') grid[nr][nc]++;
            else grid[nr][nc]--;
        }
    }

    public static void lineBomb(int r, int c, char oper) {
        int[] dr = {-2, -1, 0, 1, 2};
        int[] dc = {0, 0, 0, 0, 0};

        bomb(r, c, oper, dr, dc);
    }

    public static void crossBomb(int r, int c, char oper) {
        int[] dr = {0, -1, 0, 1, 0};
        int[] dc = {0, 0, 1, 0, -1};

        bomb(r, c, oper, dr, dc);
    }

    public static void xBomb(int r, int c, char oper) {
        int[] dr = {0, -1, -1, 1, 1};
        int[] dc = {0, -1, 1, 1, -1};

        bomb(r, c, oper, dr, dc);
    }

    // 1번 이상 초토화된 칸의 수
    public static int countBombed() {
        int cnt = 0;
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                if(grid[i][j] > 0) cnt++;
        return cnt;
    }

    // idx번째 폭탄의 종류를 3가지 중 하나로 정한다
    public static void choose(int idx) {
        if(idx == coords.size()) {
            ans = Math.max(ans, countBombed());
            return;
        }

        int r = coords.get(idx).get(0);
        int c = coords.get(idx).get(1);

        lineBomb(r, c, '+');
        choose(idx + 1);
        lineBomb(r, c, '-');

        crossBomb(r, c, '+');
        choose(idx + 1);
        crossBomb(r, c, '-');

        xBomb(r, c, '+');
        choose(idx + 1);
        xBomb(r, c, '-');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                int x = sc.nextInt();
                if(x == 1) {
                    ArrayList<Integer> p = new ArrayList<>();
                    p.add(i);
                    p.add(j);
                    coords.add(p);
                }
            }
        }

        choose(0);
        System.out.println(ans);
    }
}