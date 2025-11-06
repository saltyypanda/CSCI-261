import java.util.Scanner;

public class Donut {
    static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) {
            arr[k++] = L[i++];
        }

        while (j < n2) {
            arr[k++] = R[j++];
        }
    }

    public static int select(int[] A, int k) {
        if (A.length <= 5) {
            mergeSort(A, 0, A.length - 1);
            return A[k];
        }

        int m = (A.length + 4) / 5; // ceil(A.length / 5.0)
        int[] B = new int[m];

        for (int i = 0; i < m; i++) {
            int start = i * 5;
            int end = start + 5;

            if (end > A.length) {
                end = A.length;
            }

            int groupSize = end - start;
            int[] group = new int[groupSize];

            for (int j = 0; j < groupSize; j++) {
                group[j] = A[start + j];
            }

            mergeSort(group, 0, groupSize - 1);
            B[i] = group[groupSize / 2];
        }

        int medianB = select(B, m / 2);

        int lessCount = 0, equalCount = 0, greaterCount = 0;
        for (int x : A) {
            if (x < medianB) {
                lessCount++;
            } else if (x == medianB) {
                equalCount++;
            } else {
                greaterCount++;
            }
        }

        int[] less = new int[lessCount];
        int[] equal = new int[equalCount];
        int[] greater = new int[greaterCount];

        int li = 0, ei = 0, gi = 0;
        for (int x : A) {
            if (x < medianB) {
                less[li++] = x;
            } else if (x == medianB) {
                equal[ei++] = x;
            } else {
                greater[gi++] = x;
            }
        }

        int j1 = less.length;
        int j2 = j1 + equal.length - 1;

        if (k < j1) {
            return select(less, k);
        } else if (k <= j2) {
            return medianB;
        } else {
            return select(greater, k - j2 - 1);
        }
    }

    public static int[] findBestCorner(int[][] points) {
        int n = points.length;
        int[] X = new int[n];
        int[] Y = new int[n];

        for (int i = 0; i < n; i++) {
            X[i] = points[i][0];
            Y[i] = points[i][1];
        }

        int xBest = select(X, n / 2);
        int yBest = select(Y, n / 2);
        return new int[]{xBest, yBest};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] points = new int[n][2];
        for (int i = 0; i < n; i++) {
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }

        int[] best = findBestCorner(points);
        long total = 0;

        for (int i = 0; i < n; i++) {
            total += Math.abs(points[i][0] - best[0]) + Math.abs(points[i][1] - best[1]);
        }
        
        System.out.println(total);
        sc.close();
    }
}
