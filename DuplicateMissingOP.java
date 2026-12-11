
public class DuplicateMissingOP {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 4, 5};

        int n = arr.length;
        int xor = 0;

        for (int i = 1; i <= n; i++) {
            xor ^= i;
        }

        for (int x : arr) {
            xor ^= x;
        }

        int bit = xor & -xor;

        int x = 0;
        int y = 0;

        for (int i = 1; i <= n; i++) {
            if ((i & bit) != 0) {
                x ^= i;
            } else {
                y ^= i;
            }
        }

        for (int value : arr) {
            if ((value & bit) != 0) {
                x ^= value;
            } else {
                y ^= value;
            }
        }

        int duplicate = 0;
        int missing = 0;

        for (int value : arr) {
            if (value == x) {
                duplicate = x;
                missing = y;
                break;
            } else if (value == y) {
                duplicate = y;
                missing = x;
                break;
            }
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);
    }
}
