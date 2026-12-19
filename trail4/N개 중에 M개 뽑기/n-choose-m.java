import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 10;

    public static int m, n;
    public static int[] arr = new int[MAX_NUM];

    public static void print() {
        for(int i = 0; i < m; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void simulate(int idx, int cur) {
        if(idx == m) {
            print();
            return;
        }

        for(int i = cur; i <= n; i++) {
            arr[idx] = i;
            simulate(idx + 1, i + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        
        simulate(0, 1);
    }
}