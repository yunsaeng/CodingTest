import java.util.*;

public class Main {
    static int n, cnt = 0;
    static int[] arr;

    static boolean isBeautiful() {
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && arr[j] == arr[i]) j++;   // 같은 숫자가 이어지는 구간 [i, j)
            if ((j - i) % arr[i] != 0) return false; // 길이가 숫자의 배수가 아니면 탈락
            i = j;
        }
        return true;
    }

    static void choose(int idx) {
        if (idx == n) {
            if (isBeautiful()) cnt++;
            return;
        }
        for (int d = 1; d <= 4; d++) {
            arr[idx] = d;
            choose(idx + 1);
        }
    }

    public static void main(String[] args) {
        n = new Scanner(System.in).nextInt();
        arr = new int[n];
        choose(0);
        System.out.println(cnt);
    }
}
