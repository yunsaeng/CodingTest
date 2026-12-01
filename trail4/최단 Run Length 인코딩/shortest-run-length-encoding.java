import java.util.Scanner;

public class Main {
    public static char[] A;

    public static void rotate() {
        char temp = A[A.length - 1];
        for (int i = A.length - 1; i >= 1; i--) A[i] = A[i - 1];
        A[0] = temp;
    }

    public static int encodingLen() {
        int len = 0;
        int cnt = 1;
        for (int i = 1; i <= A.length; i++) {
            if (i < A.length && A[i] == A[i - 1]) {
                cnt++;
            } else {
                len += 1 + String.valueOf(cnt).length();
                cnt = 1;
            }
        }
        return len;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        A = sc.next().toCharArray();

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < A.length; i++) {
            rotate();
            ans = Math.min(ans, encodingLen());
        }

        System.out.println(ans);
    }
}