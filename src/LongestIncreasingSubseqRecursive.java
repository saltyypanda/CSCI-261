import java.util.Scanner;

public class LongestIncreasingSubseqRecursive {
    static int incrSubseqRecursive(int[] A, int j) {
        if (j == 0) return 1;
        int maxLen = 1;
        for (int i = 0; i < j; i++) {
            if (A[i] < A[j]) {
                int len = incrSubseqRecursive(A, i) + 1;
                if (len > maxLen) maxLen = len;
            }
        }
        return maxLen;
    }

    static int findLIS(int[] A, int n) {
        int maxOverall = 1;
        for (int j = 0; j < n; j++) {
            int len = incrSubseqRecursive(A, j);
            if (len > maxOverall) maxOverall = len;
        }
        return maxOverall;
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
