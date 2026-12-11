
public class MedianTwoArrays {
    public static void main(String[] args) {

        int[] a = {1, 3};
        int[] b = {2};

        if (a.length > b.length) {
            int[] temp = a;
            a = b;
            b = temp;
        }

        int m = a.length;
        int n = b.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int cut1 = (low + high) / 2;
            int cut2 = (m + n + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ?
                Integer.MIN_VALUE : a[cut1 - 1];

            int left2 = (cut2 == 0) ?
                Integer.MIN_VALUE : b[cut2 - 1];

            int right1 = (cut1 == m) ?
                Integer.MAX_VALUE : a[cut1];

            int right2 = (cut2 == n) ?
                Integer.MAX_VALUE : b[cut2];

            if (left1 <= right2 && left2 <= right1) {

                if ((m + n) % 2 == 0) {
                    double median =
                        ((double) Math.max(left1, left2)
                        + Math.min(right1, right2)) / 2;

                    System.out.println(median);

                } else {
                    System.out.println(
                        Math.max(left1, left2)
                    );
                }

                return;

            } else if (left1 > right2) {
                high = cut1 - 1;

            } else {
                low = cut1 + 1;
            }
        }
    }
}
