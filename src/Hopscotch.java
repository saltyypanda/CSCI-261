import java.util.Scanner;

public class Hopscotch {
    static int maxSum(int[] A, int n) {
        if (n == 0) return 0;
        if (n == 1) return A[0];
        if (n == 2) return A[0] + A[2 >= n ? 0 : 1];
        int[] dp = new int[n];
        dp[0] = A[0];
        if (n > 1) dp[1] = A[0];
        if (n > 2) dp[2] = A[0] + A[2];
        for (int i = 3; i < n; i++) {
            dp[i] = A[i] + Math.max(dp[i - 2], dp[i - 3]);
        }
        int res = dp[n - 1];
        if (n > 2) res = Math.max(res, dp[n - 2]);
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < n; i++) A[i] = sc.nextInt();
        System.out.println(maxSum(A, n));
        sc.close();
    }
}
