import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n;
    public static int m;
    public static int q;
    public static int[][] a = new int[MAX_NUM][MAX_NUM];

    public static void rotate(int r, char d) {
        int t = d == 'L' ? 1 : m - 1;

        int[] res = new int[m];
        for(int i = 0; i < m; i++) res[(i + t) % m] = a[r][i];
        a[r] = res;
    }

    public static boolean canSpreadUp(int r) {
        if(r == 0) return false;

        for(int i = 0; i < m; i++) {
            if(a[r][i] == a[r-1][i]) return true;
        }
        return false;
    }

        public static boolean canSpreadDown(int r) {
        if(r == n - 1) return false;

        for(int i = 0; i < m; i++) {
            if(a[r][i] == a[r+1][i]) return true;
        }
        return false;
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

            int prevR = r;
            char prevD = d;
            while(canSpreadDown(prevR)) {
                prevR++;
                prevD = prevD == 'L' ? 'R' : 'L';
                rotate(prevR, prevD);
            }

            prevR = r;
            prevD = d;
            while(canSpreadUp(prevR)) {
                prevR--;
                prevD = prevD == 'L' ? 'R' : 'L';
                rotate(prevR, prevD);
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}