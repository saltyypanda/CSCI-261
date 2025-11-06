import java.util.Scanner;

public class LongestIncreasingSubseqDP {
    static int findLIS(int[] A, int n) {
        if (n == 0) return 0;
        int[] dp = new int[n];
        int maxLen = 1;
        for (int i = 0; i < n; i++) dp[i] = 1;
        for (int j = 1; j < n; j++) {
            for (int i = 0; i < j; i++) {
                if (A[i] < A[j] && dp[i] + 1 > dp[j]) dp[j] = dp[i] + 1;
            }
            if (dp[j] > maxLen) maxLen = dp[j];
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < n; i++) A[i] = sc.nextInt();
        System.out.println(findLIS(A, n));
        sc.close();
    }
}
