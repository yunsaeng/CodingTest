import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] arr = new int[n * 2];
        for (int i = 0; i < n * 2; i++) arr[i] = sc.nextInt();

        t %= (n * 2);

        // t만큼 오른쪽으로 회전한 결과를 res에 저장
        int[] res = new int[n * 2];
        for (int i = 0; i < n * 2; i++)
            res[(i + t) % (n * 2)] = arr[i];

        // 첫째 줄: 앞의 n개
        for (int i = 0; i < n; i++) System.out.print(res[i] + " ");
        System.out.println();

        // 둘째 줄: 뒤의 n개
        for (int i = n; i < n * 2; i++) System.out.print(res[i] + " ");
        System.out.println();
    }
}