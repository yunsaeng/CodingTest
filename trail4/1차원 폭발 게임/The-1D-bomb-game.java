import java.util.Scanner;

public class Main {
    public static final int MAX_NUM = 100;

    public static int n, m;
    public static int[] bombs = new int[MAX_NUM];
    public static int[] temp = new int[MAX_NUM];
    public static boolean[] explode = new boolean[MAX_NUM];

    // 이번 턴에 터질 모든 묶음을 표시. 하나라도 터지면 true
    public static boolean markRuns() {
        boolean any = false;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j + 1 < n && bombs[j + 1] == bombs[i]) j++;
            if (j - i + 1 >= m) {
                for (int k = i; k <= j; k++) explode[k] = true;
                any = true;
            }
            i = j + 1;
        }
        return any;
    }

    // 표시된 폭탄을 모두 지우고 남은 것을 앞으로 당김
    public static void removeMarked() {
        int idx = 0;
        for (int i = 0; i < n; i++)
            if (!explode[i]) temp[idx++] = bombs[i];

        n = idx;
        for (int i = 0; i < n; i++) bombs[i] = temp[i];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        for (int i = 0; i < n; i++) bombs[i] = sc.nextInt();

        while (markRuns()) {
            removeMarked();
            for (int i = 0; i < MAX_NUM; i++) explode[i] = false;
        }

        System.out.println(n);
        for (int i = 0; i < n; i++) System.out.println(bombs[i]);
    }
}