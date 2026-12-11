
public class BitonicSubarray {
    public static void main(String[] args) {

        int[] arr = {12, 4, 78, 90, 45, 23};

        int n = arr.length;

        int[] inc = new int[n];
        int[] dec = new int[n];

        for (int i = 0; i < n; i++) {
            inc[i] = 1;
            dec[i] = 1;
        }

        for (int i = 1; i < n; i++) {

            if (arr[i] > arr[i - 1]) {
                inc[i] = inc[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] > arr[i + 1]) {
                dec[i] = dec[i + 1] + 1;
            }
        }

        int maxLength = 1;

        for (int i = 0; i < n; i++) {

            int length = inc[i] + dec[i] - 1;

            maxLength = Math.max(maxLength, length);
        }

        System.out.println(maxLength);
    }
}
