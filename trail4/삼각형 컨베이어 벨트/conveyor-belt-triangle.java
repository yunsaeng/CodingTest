import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] arr = new int[n * 3];
        for(int i = 0; i < n * 3; i++) arr[i] = sc.nextInt();

        t %= (n * 3);

        int[] res = new int[n * 3];
        for(int i = 0; i < n * 3; i++) res[(i + t) % (n * 3)] = arr[i];

        for(int i = 0; i < n; i++) System.out.print(res[i] + " ");
        System.out.println();

        for(int i = n; i < n * 2; i++) System.out.print(res[i] + " ");
        System.out.println();

        for(int i = n * 2; i < n * 3; i++) System.out.print(res[i] + " ");
        System.out.println();
    }
}