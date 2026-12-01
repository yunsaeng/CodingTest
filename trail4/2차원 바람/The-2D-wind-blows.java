import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n, m, q;
    public static int[][] building = new int[MAX_NUM][MAX_NUM];

    public static void rotate(int r1, int c1, int r2, int c2) {
        int temp = building[r1][c1];

        // 1. 왼쪽 변: 아래 값을 위로 당김
        for (int r = r1; r < r2; r++) building[r][c1] = building[r + 1][c1];
        // 2. 아랫변: 오른쪽 값을 왼쪽으로 당김
        for (int c = c1; c < c2; c++) building[r2][c] = building[r2][c + 1];
        // 3. 오른쪽 변: 위 값을 아래로 당김
        for (int r = r2; r > r1; r--) building[r][c2] = building[r - 1][c2];
        // 4. 윗변: 왼쪽 값을 오른쪽으로 당김
        for (int c = c2; c > c1 + 1; c--) building[r1][c] = building[r1][c - 1];

        building[r1][c1 + 1] = temp;
    }

    public static int translate(int r, int c) {
        int[] dirR = {-1, 0, 1, 0};
        int[] dirC = {0, 1, 0, -1};

        int cnt = 1, sum = building[r][c];
        for(int d = 0; d < 4; d++) {
            int nr = r + dirR[d];
            int nc = c + dirC[d];

            if(nr < 0 || nr >= n || nc < 0 || nc >= m) continue;

            cnt++;
            sum += building[nr][nc];
        }

        return sum / cnt;
    }

    public static void translateAll(int r1, int c1, int r2, int c2) {
        int[][] temp = new int[MAX_NUM][MAX_NUM];

        for(int r = r1; r <= r2; r++) {
            for(int c = c1; c <= c2; c++) {
                temp[r][c] = translate(r, c);
            }
        }

        for(int r = r1; r <= r2; r++) {
            for(int c = c1; c <= c2; c++) {
                building[r][c] = temp[r][c];
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        q = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                building[i][j] = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int r1 = sc.nextInt() - 1;
            int c1 = sc.nextInt() - 1;
            int r2 = sc.nextInt() - 1;
            int c2 = sc.nextInt() - 1;

            rotate(r1, c1, r2, c2);
            translateAll(r1, c1, r2, c2);
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(building[i][j] + " ");
            }
            System.out.println();
        }
    }
}