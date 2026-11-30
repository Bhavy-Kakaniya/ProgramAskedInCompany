public class _21to30 {
    public static void _21() {
        int[] arr = { 6, 8, 0, 1, 3 };
        int[] ans = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            boolean isFound = false;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    ans[i] = arr[j];
                    isFound = true;
                    break;
                }
            }
            if (!isFound) {
                ans[i] = -1;
            }
        }

        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i]);
        }
    }

    public static void _22() {
        int n = 24, k = 6;
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
            if (count == k) {
                System.out.println(i);
                break;
            }
        }
    }

    public static void _23() {
        int arr[] = { 4, 5, 1, 2, 3 };
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void _24() {
        // easy
    }

    public static void _25() {
        int arr[] = { 3, 5, 1, 7 };
        int target = 8;
        int diff;
        int ans[] = new int[2];
        for (int i = 0; i < arr.length; i++) {
            diff = target - arr[i];
            for (int j = 0; j < arr.length; j++) {
                if ((i != j) && (diff == arr[j])) {
                    ans[0] = j;
                    ans[1] = i;
                    break;
                }
            }
        }
        System.out.println(ans[0] + ", " + ans[1]);
    }

    public static void _26() {
        int[] arr = { 10, 20, 30, 40 };
        int[] ans = new int[arr.length];
        int n = ans.length;
        int firstHalf = 0;
        int secondHalf = n / 2;
        for (int i = 0; i < n; i += 2) {
            ans[i] = arr[firstHalf++];
            ans[i + 1] = arr[secondHalf++];
        }

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }

    public static void _27() {
        // happy
    }

    public static void _28() {
        int n = 7;
        for (int num = 99999; num >= 10000; num--) {
            int count = 0;
            int num_ = num;
            while (num_ != 0) {
                int digit = num_ % 10;
                if (digit == n) {
                    count++;
                }
                num_ /= 10;
            }
            if (count == 2 && isPrime(num)) {
                System.out.println(num);
                break;
            }
        }
    }

    public static boolean isPrime(int n) {
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void _29() {
        int[] red = { 2, 7, 4, 1 };
        int[] blue = { 3, 5, 6, 2 };

        int i = 0, j = 1;
        int sum1 = 0;

        while (i < red.length) {
            sum1 += red[i];
            i += 2;
        }
        while (j < blue.length) {
            sum1 += blue[j];
            j += 2;
        }

        i = 1;
        j = 0;
        int sum2 = 0;

        while (i < red.length) {
            sum2 += red[i];
            i += 2;
        }
        while (j < blue.length) {
            sum2 += blue[j];
            j += 2;
        }
        int sum = Math.max(sum1, sum2);
        System.out.println(sum);
    }

    public static void _30() {
        int[] arr = { 1, 2, 3, 3 };
        for (int i = 0; i < arr.length - 1; i++) {
            if (sum(arr, 0, i) == sum(arr, i + 1, arr.length)) {
                System.out.println(arr[i] + " is pivot");
                return;
            }
        }
        System.out.println("not found");
    }

    public static int sum(int arr[], int start, int end) {
        int sum = 0;
        for (int i = start; i < end; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public static void _31() {
        int units = 50;
        double bill = 0;
        if (units <= 30) {
            bill = 2.7 * units;
        } else if (units > 30 && units <= 100) {
            bill = ((units - 30) * 4) + (2.7 * 30);
        } else if (units > 100 && units <= 200) {
            bill = ((units - 100) * 5.4) + (70 * 4) + (2.7 * 30);
        } else if (units > 200) {
            bill = ((units - 200) * 6.4) + (100 * 5.4) + (70 * 4) + (2.7 * 30);
        }
        if (bill < 125) {
            bill = 125;
        }
    }

    public static void main(String[] args) {
        // _21();
        // _22();
        // _23();
        // _25();
        // _26();
        // _28();
        // _29();
        _30();
    }
}