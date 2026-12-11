import java.util.Arrays;

public class MaxMinBF {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};

        int n = arr.length;
        int[] result = new int[n];

        int left = 0;
        int right = n - 1;

        int index = 0;

        while (left <= right) {

            result[index] = arr[right];
            index++;
            right--;

            if (left <= right) {
                result[index] = arr[left];
                index++;
                left++;
            }
        }

        System.out.println(Arrays.toString(result));
    }
}