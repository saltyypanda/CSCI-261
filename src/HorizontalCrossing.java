import java.util.Scanner;

public class HorizontalCrossing {
    static void mergeSort(int[] arr, int[] type, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, type, left, mid);
            mergeSort(arr, type, mid + 1, right);
            merge(arr, type, left, mid, right);
        }
    }

    static void merge(int[] arr, int[] type, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        int[] Ltype = new int[n1];
        int[] Rtype = new int[n2];
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
            Ltype[i] = type[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
            Rtype[j] = type[mid + 1 + j];
        }
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] < R[j] || (L[i] == R[j] && Ltype[i] < Rtype[j])) {
                arr[k] = L[i];
                type[k] = Ltype[i];
                i++;
            } else {
                arr[k] = R[j];
                type[k] = Rtype[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = L[i];
            type[k] = Ltype[i];
            i++; k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            type[k] = Rtype[j];
            j++; k++;
        }
    }

    public static int maxCrossings(int[][] vertices) {
        int n = vertices.length;
        int[] yValues = new int[2 * n];
        int[] eventType = new int[2 * n];
        int eCount = 0;
        for (int i = 0; i < n; i++) {
            int y1 = vertices[i][1];
            int y2 = vertices[(i + 1) % n][1];
            if (y1 == y2) continue;
            int low = Math.min(y1, y2);
            int high = Math.max(y1, y2);
            yValues[eCount] = low;
            eventType[eCount] = +1;
            eCount++;
            yValues[eCount] = high;
            eventType[eCount] = -1;
            eCount++;
        }
        mergeSort(yValues, eventType, 0, eCount - 1);
        int active = 0, maxCross = 0;
        for (int i = 0; i < eCount; i++) {
            active += eventType[i];
            if (active > maxCross) maxCross = active;
        }
        return maxCross;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] vertices = new int[n][2];
        for (int i = 0; i < n; i++) {
            vertices[i][0] = sc.nextInt();
            vertices[i][1] = sc.nextInt();
        }
        System.out.println(maxCrossings(vertices));
        sc.close();
    }
}
