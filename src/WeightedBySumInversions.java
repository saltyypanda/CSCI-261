import java.util.Scanner;

public class WeightedBySumInversions {
    public static long countWeightedInversions(int[] arr) {
        int n = arr.length;
        int[] temp = new int[n];
        long[] prefix = new long[n];
        return sortAndCount(arr, temp, prefix, 0, n - 1);
    }

    private static long sortAndCount(int[] arr, int[] temp, long[] prefix, int left, int right) {
        if (left >= right) return 0;
        int mid = (left + right) / 2;
        long count = 0;
        count += sortAndCount(arr, temp, prefix, left, mid);
        count += sortAndCount(arr, temp, prefix, mid + 1, right);
        count += mergeAndCount(arr, temp, prefix, left, mid, right);
        return count;
    }

    private static long mergeAndCount(int[] arr, int[] temp, long[] prefix, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        long[] suffixSum = new long[n1 + 1];
        suffixSum[n1] = 0;
        for (int i = n1 - 1; i >= 0; i--) {
            suffixSum[i] = suffixSum[i + 1] + L[i];
        }

        int i = 0, j = 0, k = left;
        long count = 0;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                int numRemaining = n1 - i;
                long sumRemaining = suffixSum[i];
                count += sumRemaining + (long) numRemaining * R[j];
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        long result = countWeightedInversions(arr);
        System.out.println(result);
        sc.close();
    }
}
