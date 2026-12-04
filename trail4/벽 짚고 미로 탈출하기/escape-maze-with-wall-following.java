import java.util.Scanner;

public class Main {
    static int n;
    static char[][] maze;
    static boolean[][][] visited;
    // 시계 방향 순서: 오른쪽, 아래, 왼쪽, 위
    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};

    static boolean inRange(int r, int c) {
        return 0 <= r && r < n && 0 <= c && c < n;
    }

    static boolean isWall(int r, int c) {
        return inRange(r, c) && maze[r][c] == '#';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int r = sc.nextInt() - 1;   // 행 먼저 (문제 입력 형식 확인)
        int c = sc.nextInt() - 1;
        maze = new char[n][];
        for (int i = 0; i < n; i++) maze[i] = sc.next().toCharArray();
        visited = new boolean[n][n][4];

        int d = 0, time = 0;        // 처음엔 오른쪽을 봄
        while (inRange(r, c)) {
            if (visited[r][c][d]) {  // 같은 위치+방향 재방문 = 무한 루프
                System.out.println(-1);
                return;
            }
            visited[r][c][d] = true;

            int nr = r + dr[d], nc = c + dc[d];
            if (isWall(nr, nc)) {
                d = (d + 3) % 4;            // 앞이 벽: 왼쪽으로 회전 (시간 0)
            } else if (!inRange(nr, nc)) {
                r = nr; c = nc; time++;     // 앞이 바깥: 탈출
            } else {
                int rd = (d + 1) % 4;       // 이동한 칸 기준 오른쪽
                int rr = nr + dr[rd], rc = nc + dc[rd];
                if (isWall(rr, rc)) {
                    r = nr; c = nc; time++;               // 오른쪽에 벽 있음: 한 칸만 이동
                } else {
                    r = rr; c = rc; d = rd; time += 2;    // 벽 없음: 꺾어서 한 칸 더
                }
            }
        }
        System.out.println(time);
    }
}