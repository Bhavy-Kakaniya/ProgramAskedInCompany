public class _31to40 {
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

    public static void _32() {

    }

    public static void _33() {
        int[] arr = { 1, 2, 5, 6, 3, 4 };
        int k = 3;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length - k; i++) {
            int currSum = sum(arr, i, i + k);
            if (maxSum < currSum) {
                maxSum = currSum;
            }
        }
        System.out.println(maxSum);
    }

    public static int sum(int arr[], int start, int end) {
        int ans = 0;
        for (int i = start; i < end; i++) {
            ans += arr[i];
        }
        return ans;
    }

    public static void _34() {
        String[] str = { "flowers", "flow", "fly", "flight" };
        int minLength = Integer.MAX_VALUE;
        for (int i = 0; i < str.length; i++) {
            minLength = Math.min(str[i].length(), minLength);
        }
        int k = 0;
        for (int i = 0; i < minLength; i++) {
            char ch = str[0].charAt(i);
            for (int j = 1; j < str.length; j++) {
                if (ch != str[j].charAt(i)) {
                    print(i, str[0]);
                    return;
                }
            }
            k++;
        }
    }

    public static void print(int a, String s) {
        String ans = "";
        for (int i = 0; i < a; i++) {
            ans += s.charAt(i);
        }
        System.out.println(ans);
    }

    public static void _35() {
        int[] arr = { 1, 2, 3, 2, 4, 1, 5, 1 };
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
        }
        System.out.println(count / 2);
    }

    public static void main(String[] args) {
        // _31();
        // _33();
        // _34();
        _35();
    }
}