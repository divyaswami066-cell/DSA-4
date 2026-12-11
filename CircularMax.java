public class CircularMax {
    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        int total = 0;

        int currentMax = 0;
        int maxSum = Integer.MIN_VALUE;

        int currentMin = 0;
        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            total += arr[i];

            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSum = Math.max(maxSum, currentMax);

            currentMin = Math.min(arr[i], currentMin + arr[i]);
            minSum = Math.min(minSum, currentMin);
        }

        if (maxSum < 0) {
            System.out.println(maxSum);
        } else {
            int circularMax = total - minSum;

            System.out.println(Math.max(maxSum, circularMax));
        }
    }
}