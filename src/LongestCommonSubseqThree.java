import java.util.Scanner;

public class LongestCommonSubseqThree {
    public static int[] findLCS(int p, int q, int r, int[] a, int[] b, int[] c) {
        int[][][] s = new int[p + 1][q + 1][r + 1];
        for (int i = 1; i <= p; i++) {
            for (int j = 1; j <= q; j++) {
                for (int k = 1; k <= r; k++) {
                    if (a[i] == b[j] && b[j] == c[k])
                        s[i][j][k] = s[i - 1][j - 1][k - 1] + 1;
                    else
                        s[i][j][k] = Math.max(Math.max(s[i - 1][j][k], s[i][j - 1][k]), s[i][j][k - 1]);
                }
            }
        }
        int len = s[p][q][r];
        int[] seq = new int[len];
        int i = p, j = q, k = r, index = len - 1;
        while (i > 0 && j > 0 && k > 0) {
            if (a[i] == b[j] && b[j] == c[k]) {
                seq[index--] = a[i];
                i--; j--; k--;
            } else if (s[i - 1][j][k] >= s[i][j - 1][k] && s[i - 1][j][k] >= s[i][j][k - 1])
                i--;
            else if (s[i][j - 1][k] >= s[i][j][k - 1])
                j--;
            else
                k--;
        }
        System.out.println(len);
        return seq;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int q = sc.nextInt();
        int r = sc.nextInt();
        int[] a = new int[p + 1];
        int[] b = new int[q + 1];
        int[] c = new int[r + 1];
        for (int i = 1; i <= p; i++) a[i] = sc.nextInt();
        for (int i = 1; i <= q; i++) b[i] = sc.nextInt();
        for (int i = 1; i <= r; i++) c[i] = sc.nextInt();
        int[] seq = findLCS(p, q, r, a, b, c);
        for (int i = 0; i < seq.length; i++) {
            System.out.print(seq[i]);
            if (i < seq.length - 1) System.out.print(" ");
        }
        System.out.println();
        sc.close();
    }
}
