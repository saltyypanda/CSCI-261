import java.util.Scanner;

public class Planters {
    private class MergeSort {
        public static void mergeSort(int[] sizes, boolean[] occupied, int left, int right) {
            if (left < right) {
                int mid = (left + right) / 2;
                mergeSort(sizes, occupied, left, mid);
                mergeSort(sizes, occupied, mid + 1, right);
                merge(sizes, occupied, left, mid, right);
            }
        }

        private static void merge(int[] sizes, boolean[] occupied, int left, int mid, int right) {
            int n1 = mid - left + 1;
            int n2 = right - mid;

            int[] leftSizes = new int[n1];
            boolean[] leftOcc = new boolean[n1];
            int[] rightSizes = new int[n2];
            boolean[] rightOcc = new boolean[n2];

            for (int i = 0; i < n1; i++) {
                leftSizes[i] = sizes[left + i];
                leftOcc[i] = occupied[left + i];
            }
            for (int j = 0; j < n2; j++) {
                rightSizes[j] = sizes[mid + 1 + j];
                rightOcc[j] = occupied[mid + 1 + j];
            }

            int i = 0, j = 0, k = left;
            while (i < n1 && j < n2) {
                if (leftSizes[i] <= rightSizes[j]) {
                    sizes[k] = leftSizes[i];
                    occupied[k] = leftOcc[i];
                    i++;
                } else {
                    sizes[k] = rightSizes[j];
                    occupied[k] = rightOcc[j];
                    j++;
                }
                k++;
            }
            while (i < n1) {
                sizes[k] = leftSizes[i];
                occupied[k] = leftOcc[i];
                i++;
                k++;
            }
            while (j < n2) {
                sizes[k] = rightSizes[j];
                occupied[k] = rightOcc[j];
                j++;
                k++;
            }
        }
    }

    static int firstLargerValue(int[] values, int x) {
        int left = 0, right = values.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (values[mid] <= x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    static int find(int[] parent, int x) {
        if (x >= parent.length) return x;
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p = sc.nextInt();
        int r = sc.nextInt();
        int n = p + r;

        int[] sizes = new int[n];
        boolean[] hasPlantOriginally = new boolean[n];

        for (int i = 0; i < p; i++) {
            sizes[i] = sc.nextInt();
            hasPlantOriginally[i] = true;
        }

        for (int i = 0; i < r; i++) {
            sizes[p + i] = sc.nextInt();
            hasPlantOriginally[p + i] = false;
        }

        MergeSort.mergeSort(sizes, hasPlantOriginally, 0, n - 1);

        int[] parent = new int[n + 1];
        for (int i = 0; i <= n; i++) parent[i] = i;

        for (int i = n - 1; i >= 0; i--) {
            if (!hasPlantOriginally[i]) continue;

            int start = firstLargerValue(sizes, sizes[i]);
            int dest = find(parent, start);
            if (dest == n) {
                System.out.println("NO");
                sc.close();
                return;
            }
            parent[dest] = find(parent, dest + 1);
        }

        System.out.println("YES");
        sc.close();
    }
}