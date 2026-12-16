package Array.Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class MergeSort {

    static void sort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;
        sort(arr, start, mid);
        sort(arr, mid + 1, end);
        merge(arr, start, mid, end);
    }

    static void merge(int[] arr, int start, int mid, int end) {
        int[] mix = new int[end - start + 1];

        int i = start;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                mix[k] = arr[i];
                i++;
            } else {
                mix[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            mix[k] = arr[i];
            i++;
            k++;
        }
        while (j <= end) {
            mix[k] = arr[j];
            j++;
            k++;
        }

        for (k = 0; k < mix.length; k++) {
            arr[start + k] = mix[k];
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            sort(arr, 0, arr.length - 1);
            System.out.println(Arrays.toString(arr));
        }
    }
}
