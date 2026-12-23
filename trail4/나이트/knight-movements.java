import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class Tuple {
    int r, c, step;
    public Tuple(int r, int c, int step) {
        this.r = r;
        this.c = c;
        this.step = step;
    }
}

public class Main {
    public static final int MAX_NUM = 100;
    public static final int[] dr = {-2, -2, -1, -1, 1, 1, 2, 2};
    public static final int[] dc = {-1, 1, -2, 2, -2, 2, -1, 1};

    public static int n, sr, sc, er, ec;
    public static boolean[][] visited = new boolean[MAX_NUM][MAX_NUM];
    public static Queue<Tuple> q = new ArrayDeque<>();

    public static boolean inRange(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    public static int bfs() {
        q.add(new Tuple(sr, sc, 0));
        visited[sr][sc] = true;

        while(!q.isEmpty()) {
            Tuple tp = q.poll();
            int r = tp.r;
            int c = tp.c;
            int step = tp.step;

            if(r == er && c == ec) return step;

            for(int i = 0; i < 8; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];
                if(inRange(nr, nc) && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    q.add(new Tuple(nr, nc, step + 1));
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        n = scanner.nextInt();
        sr = scanner.nextInt() - 1;
        sc = scanner.nextInt() - 1;
        er = scanner.nextInt() - 1;
        ec = scanner.nextInt() - 1;
        
        System.out.println(bfs());
    }
}