import java.util.Scanner;

public class Main {
    public static final int MAX_N = 8;

    public static int n;
    public static int[] nums = new int[MAX_N];
    public static boolean[] check = new boolean[MAX_N + 1];

    public static void print() {
        for(int i = 0; i < n; i++) System.out.print(nums[i] + " ");
        System.out.println();
    }

    public static void simulate(int len) {
        if(len == n) {
            print();
            return;
        }

        for(int i = 1; i <= n; i++) {
            if(check[i]) continue;

            check[i] = true;
            nums[len] = i;
            simulate(len + 1);
            check[i] = false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        n = sc.nextInt();

        simulate(0);
    }
}