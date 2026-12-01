import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n, m, q;
    public static int[][] a = new int[MAX_NUM][MAX_NUM];

    public static void rotate(int r, char d) {
        int t = d == 'L' ? 1 : m - 1;

        int[] res = new int[m];
        for (int i = 0; i < m; i++) res[(i + t) % m] = a[r][i];
        for (int i = 0; i < m; i++) a[r][i] = res[i];
    }

    public static boolean canSpread(int r1, int r2) {
        if (r2 < 0 || r2 >= n) return false;
        for (int i = 0; i < m; i++)
            if (a[r1][i] == a[r2][i]) return true;
        return false;
    }

    public static char flip(char d) {
        return d == 'L' ? 'R' : 'L';
    }

    public static void propagate(int r, char d, int dir) {
        while (canSpread(r, r + dir)) {
            r += dir;
            d = flip(d);
            rotate(r, d);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        q = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                a[i][j] = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int r = sc.nextInt() - 1;
            char d = sc.next().charAt(0);

            rotate(r, d);
            propagate(r, d, 1);
            propagate(r, d, -1);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }
}