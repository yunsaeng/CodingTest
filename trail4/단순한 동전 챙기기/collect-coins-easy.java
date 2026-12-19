import java.util.*;

public class Main {
    static int n, sr, sc, er, ec;
    static int[] cr = new int[10], cc = new int[10];
    static boolean[] has = new boolean[10];
    static int ans = Integer.MAX_VALUE;

    static int dist(int r1, int c1, int r2, int c2) {
        return Math.abs(r1 - r2) + Math.abs(c1 - c2);
    }

    // num: 이번에 볼 코인 번호, (r, c): 현재 위치, cnt: 주운 개수, len: 지금까지 이동 횟수
    static void simulate(int num, int r, int c, int cnt, int len) {
        if(num == 10) {
            if(cnt >= 3) ans = Math.min(ans, len + dist(r, c, er, ec));
            return;
        }
        if(has[num])   // 줍는 경우
            simulate(num + 1, cr[num], cc[num], cnt + 1, len + dist(r, c, cr[num], cc[num]));
        simulate(num + 1, r, c, cnt, len);   // 건너뛰는 경우
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        n = in.nextInt();
        for(int i = 0; i < n; i++) {
            String line = in.next();
            for(int j = 0; j < n; j++) {
                char ch = line.charAt(j);
                if(ch == 'S') { sr = i; sc = j; }
                else if(ch == 'E') { er = i; ec = j; }
                else if(ch != '.') {
                    int k = ch - '0';
                    has[k] = true; cr[k] = i; cc[k] = j;
                }
            }
        }
        simulate(1, sr, sc, 0, 0);
        System.out.println(ans == Integer.MAX_VALUE ? -1 : ans);
    }
}
