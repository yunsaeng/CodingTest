import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n;
    public static int[] blocks = new int[MAX_NUM];
    public static int[] temp = new int[MAX_NUM];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        for (int i = 0; i < n; i++) blocks[i] = sc.nextInt();

        for(int tc = 0; tc < 2; tc++) {
            int s = sc.nextInt() - 1, e = sc.nextInt() - 1;
            int idx = 0;
            for(int i = 0; i < n; i++) {
                if(i >= s && i <= e) continue;
                temp[idx++] = blocks[i];
            }

            n -= e - s + 1;
            for(int i = 0; i < n; i++) blocks[i] = temp[i];
        }

        System.out.println(n);
        for(int i = 0; i < n; i++) System.out.println(blocks[i]);
    }
}