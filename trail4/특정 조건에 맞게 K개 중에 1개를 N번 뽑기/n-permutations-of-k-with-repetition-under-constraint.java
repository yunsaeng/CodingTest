import java.util.Scanner;

public class Main {
    public static int k, n;
    public static int[] arr = new int[8];

    public static void print() {
        for(int i = 0; i < n; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void simulate(int len) {
        if(len == n) {
            print();
            return;
        }

        for(int i = 1; i <= k; i++) {
            if(len >= 2 && arr[len - 2] == i && arr[len - 1] == i) continue;
            arr[len] = i;
            simulate(len + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        k = sc.nextInt();
        n = sc.nextInt();
        
        simulate(0);
    }
}