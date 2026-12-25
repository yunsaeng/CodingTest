import java.util.Scanner;

public class Main {
    public static final int MAX_N = 45;
    public static int n;

    public static int[] memo = new int[MAX_N + 1];

    public static int fibo(int num) {
        if(memo[num] != 0) return memo[num];

        if(num <= 2) memo[num] = 1;
        else memo[num] = fibo(num - 2) + fibo(num - 1);

        return memo[num];
    } 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        System.out.println(fibo(n));
    }
}