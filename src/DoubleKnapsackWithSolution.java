import java.util.Scanner;

public class DoubleKnapsackWithSolution {
    public static int[][][] solveKnapsack(int n, int W1, int W2, int[] w, int[] c) {
        int[][][] dp = new int[n + 1][W1 + 1][W2 + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= W1; j++) {
                for (int k = 0; k <= W2; k++) {
                    dp[i][j][k] = dp[i - 1][j][k];
                    if (j >= w[i]) dp[i][j][k] = Math.max(dp[i][j][k], dp[i - 1][j - w[i]][k] + c[i]);
                    if (k >= w[i]) dp[i][j][k] = Math.max(dp[i][j][k], dp[i - 1][j][k - w[i]] + c[i]);
                }
            }
        }
        return dp;
    }

    public static void reconstruct(int n, int W1, int W2, int[] w, int[] c, int[][][] dp) {
        int i = n, j = W1, k = W2;
        boolean[] in1 = new boolean[n + 1];
        boolean[] in2 = new boolean[n + 1];
        while (i > 0) {
            if (dp[i][j][k] == dp[i - 1][j][k]) i--;
            else if (j >= w[i] && dp[i][j][k] == dp[i - 1][j - w[i]][k] + c[i]) {
                in1[i] = true;
                j -= w[i];
                i--;
            } else if (k >= w[i] && dp[i][j][k] == dp[i - 1][j][k - w[i]] + c[i]) {
                in2[i] = true;
                k -= w[i];
                i--;
            } else i--;
        }
        System.out.println(dp[n][W1][W2]);
        boolean first = true;
        for (int x = 1; x <= n; x++) {
            if (in1[x]) {
                if (!first) System.out.print(" ");
                System.out.print(x);
                first = false;
            }
        }
        System.out.println();
        first = true;
        for (int x = 1; x <= n; x++) {
            if (in2[x]) {
                if (!first) System.out.print(" ");
                System.out.print(x);
                first = false;
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int W1 = sc.nextInt();
        int W2 = sc.nextInt();
        int[] w = new int[n + 1];
        int[] c = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            w[i] = sc.nextInt();
            c[i] = sc.nextInt();
        }
        int[][][] dp = solveKnapsack(n, W1, W2, w, c);
        reconstruct(n, W1, W2, w, c, dp);
        sc.close();
    }
}