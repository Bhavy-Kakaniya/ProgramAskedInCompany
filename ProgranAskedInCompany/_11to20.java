public class _11to20 {

    public static void _11() {
        // form largest number
        int[] nums = { 3, 34, 30, 5, 9 };
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - i - 1; j++) {
                String ab = "" + nums[j] + nums[j + 1];
                String ba = "" + nums[j + 1] + nums[j];
                if (isSmaller(ab, ba)) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        String ans = "";
        for (int i = 0; i < nums.length; i++) {
            ans += nums[i];
        }
        System.out.println(ans);
    }

    public static boolean isSmaller(String a, String b) {
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) < b.charAt(i)) {
                return true;
            }
            if (a.charAt(i) > b.charAt(i)) {
                return false;
            }
        }
        return false;
    }

    public static void _12() {
        int arr[] = { 3, 2, 1, 0, 4 };
        int i = 0;
        while (i < arr.length) {
            if (arr[i] == 0) {
                System.out.println(0);
                return;
            }
            i += arr[i];
            if (i == arr.length - 1) {
                System.out.println(1);
                return;
            }
        }
        System.out.println(0);
    }

    public static void _13() {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        System.out.println(profit);
    }

    public static void _14() {
        // student exam
    }

    public static void _15() {
        // repeated number
        int[] arr = { 1, 3, 4, 3, 2 };
        int n = arr.length - 1;
        int sum = (n * (n + 1)) / 2;
        for (int i = 0; i < arr.length; i++) {
            sum -= arr[i];
        }
        System.out.println(sum * -1);
    }

    public static void _16() {
        int n = 5;
        // Upper
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // Lower
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void _17() {
        // perfect number
        int n = 28;
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        System.out.println(n == sum);
    }

    public static void _18() {
        // sqare root
        int n = 2025;
        int start = 0;
        int end = n;
        int ans = 0;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid <= n / mid) {
                ans = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        System.out.println(ans);
    }

    public static boolean _19() {
        int x = 113;
        if (x <= 1) {
            return false;
        }
        for (int i = 2; i < x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void _20() {
        int n = 100;
        int count = 0;
        while (n >= 5) {
            n /= 5;
            count += n;
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        // _11();
        // _12();
        // _13();
        // _15();.
        // _16();
        // _17();
        // _18();
        // System.out.print(_19());
        // _20();
    }
}