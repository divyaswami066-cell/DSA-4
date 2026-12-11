import java.util.*;

public class KthLargest {
    public static void main(String[] args) {

        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        int target = arr.length - k;

        int left = 0;
        int right = arr.length - 1;

        Random random = new Random();

        while (left <= right) {

            int pivotIndex =
                left + random.nextInt(right - left + 1);

            int pivot = arr[pivotIndex];

            int low = left;
            int mid = left;
            int high = right;

            while (mid <= high) {

                if (arr[mid] < pivot) {

                    int temp = arr[low];
                    arr[low] = arr[mid];
                    arr[mid] = temp;

                    low++;
                    mid++;

                } else if (arr[mid] > pivot) {

                    int temp = arr[mid];
                    arr[mid] = arr[high];
                    arr[high] = temp;

                    high--;

                } else {
                    mid++;
                }
            }

            if (target < low) {
                right = low - 1;

            } else if (target > high) {
                left = high + 1;

            } else {
                System.out.println(arr[target]);
                return;
            }
        }
    }
}
