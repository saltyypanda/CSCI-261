import java.util.Scanner;

public class IntervalsBreaks {
    public static void mergeSort(int[] startTimes, int[] finishTimes, int[] indices, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(startTimes, finishTimes, indices, left, mid);
            mergeSort(startTimes, finishTimes, indices, mid + 1, right);
            merge(startTimes, finishTimes, indices, left, mid, right);
        }
    }

    private static void merge(int[] startTimes, int[] finishTimes, int[] indices, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftS = new int[n1];
        int[] leftF = new int[n1];
        int[] leftIndex = new int[n1];
        int[] rightS = new int[n2];
        int[] rightF = new int[n2];
        int[] rightIndex = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftS[i] = startTimes[left + i];
            leftF[i] = finishTimes[left + i];
            leftIndex[i] = indices[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightS[j] = startTimes[mid + 1 + j];
            rightF[j] = finishTimes[mid + 1 + j];
            rightIndex[j] = indices[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftF[i] <= rightF[j]) {
                startTimes[k] = leftS[i];
                finishTimes[k] = leftF[i];
                indices[k] = leftIndex[i];
                i++;
            } else {
                startTimes[k] = rightS[j];
                finishTimes[k] = rightF[j];
                indices[k] = rightIndex[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            startTimes[k] = leftS[i];
            finishTimes[k] = leftF[i];
            indices[k] = leftIndex[i];
            i++;
            k++;
        }
        while (j < n2) {
            startTimes[k] = rightS[j];
            finishTimes[k] = rightF[j];
            indices[k] = rightIndex[j];
            j++;
            k++;
        }
    }

    public static int findIntervalsBreaks(int n, int[] startTimes, int[] finishTimes, int[][] breakMatrix) {
        int[] originalIndex = new int[n];
        for (int i = 0; i < n; i++) originalIndex[i] = i;

        mergeSort(startTimes, finishTimes, originalIndex, 0, n - 1);

        int[] dp = new int[n];
        int res = 0;
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (finishTimes[j] + breakMatrix[originalIndex[j]][originalIndex[i]] <= startTimes[i])
                    dp[i] = Math.max(dp[i], dp[j] + 1);
            }
            if (dp[i] > res) res = dp[i];
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] startTimes = new int[n];
        int[] finishTimes = new int[n];
        for (int i = 0; i < n; i++) {
            startTimes[i] = sc.nextInt();
            finishTimes[i] = sc.nextInt();
        }
        int[][] breakMatrix = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                breakMatrix[i][j] = sc.nextInt();

        System.out.println(findIntervalsBreaks(n, startTimes, finishTimes, breakMatrix));
        sc.close();
    }
}
