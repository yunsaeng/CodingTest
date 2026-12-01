import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n, r, c, m1, m2, m3, m4, dir;
    public static int[][] grid = new int[MAX_NUM][MAX_NUM];

    public static void rotate() {
        int temp = grid[r][c];
        for (int i = 1; i <= m1; i++) grid[r][c] = grid[--r][++c];
        for (int i = 1; i <= m2; i++) grid[r][c] = grid[--r][--c];
        for (int i = 1; i <= m3; i++) grid[r][c] = grid[++r][--c];
        for (int i = 1; i <  m4; i++) grid[r][c] = grid[++r][++c];
        grid[r][c] = temp;
    }

    public static void rotateReverse() {
        int temp = grid[r][c];
        for (int i = 1; i <= m4; i++) grid[r][c] = grid[--r][--c];
        for (int i = 1; i <= m3; i++) grid[r][c] = grid[--r][++c];
        for (int i = 1; i <= m2; i++) grid[r][c] = grid[++r][++c];
        for (int i = 1; i <  m1; i++) grid[r][c] = grid[++r][--c];
        grid[r][c] = temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        r = sc.nextInt() - 1;
        c = sc.nextInt() - 1;
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        m4 = sc.nextInt();
        dir = sc.nextInt();
        
        if(dir == 1) rotate(); 
        else rotateReverse();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}