public class MergeSort {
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
