import java.util.Scanner;

public class FindMaxPairsDouble {
    static void mergeSort(double[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(double[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        double[] L = new double[n1];
        double[] R = new double[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double[] a = new double[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextDouble();
        }

        int m = n * (n - 1) / 2;
        double[] sums = new double[m];
        int idx = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                sums[idx++] = a[i] + a[j];
            }
        }

        mergeSort(sums, 0, m - 1);

        int maxCount = 1;
        double bestT = sums[0];
        int count = 1;

        for (int i = 1; i < m; i++) {
            if (sums[i] == sums[i - 1]) {
                count++;
            } else {
                if (count > maxCount || (count == maxCount && sums[i - 1] < bestT)) {
                    maxCount = count;
                    bestT = sums[i - 1];
                }
                count = 1;
            }
        }
        if (count > maxCount || (count == maxCount && sums[m - 1] < bestT)) {
            maxCount = count;
            bestT = sums[m - 1];
        }

        System.out.println(maxCount + " " + String.format("%.6f", bestT));
        sc.close();
    }
}
