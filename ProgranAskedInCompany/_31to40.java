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
        int n = 5;
        for (int i = 0; i < n; i++) {
            int num = 1;
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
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
        int duplicateCount = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean alreadyChecked = false;
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyChecked = true;
                    break;
                }
            }
            if (alreadyChecked) {
                continue;
            }
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count > 1) {
                duplicateCount++;
            }
        }
        System.out.println(duplicateCount);
    }

    public static void _36() {
        int[] skills = { 5, 3, 5, 8 };
        int minimum = Integer.MAX_VALUE;
        for (int i = 0; i < skills.length; i++) {
            for (int j = 0; j < skills.length; j++) {
                if (i != j) {
                    minimum = Math.min(Math.abs(skills[i] - skills[j]), minimum);
                }
            }
        }
        System.out.println(minimum);
    }

    public static void _37() {
        int[] a = { 1, 4, 8, 10 };
        int[] b = { 2, 3, 6, 7, 9 };
        int k = 5;
        int count = 0;
        int i = 0, j = 0;
        while (count < k - 1 && i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
            count++;
        }
        if (i == a.length) {
            System.out.println(b[j + (k - 1 - count)]);
            return;
        }
        if (j == b.length) {
            System.out.println(a[i + (k - 1 - count)]);
            return;
        }
        System.out.println(Math.min(a[i], b[j]));
    }

    public static void _38() {
        int n = 5;
        for (int i = 1; i <= 2 * n - 1; i++) {
            for (int j = 1; j <= 2 * n - 1; j++) {
                if (j == 1 && i <= n) {
                    System.out.print("* ");
                } else if (j > 5 && i == 1) {
                    System.out.print("* ");
                } else if (i == n || j == n) {
                    System.out.print("* ");
                } else if ((i == ((2 * n) - 1) && j <= 5) || (j == ((2 * n) - 1) && i > 5)) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void _39() {
        int n = 5;
        for (int i = 0; i < n; i++) {
            int num = 1;
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(num + " ");
                num = num * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }

    public static void _40() {
        int[] arr = { 5, 1, 9, 7, 1, 5, 3 };
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }

            if (arr[i] < min) {
                secondMin = min;
                min = arr[i];
            } else if (arr[i] < secondMin && arr[i] != min) {
                secondMin = arr[i];
            }
        }
        System.out.println(secondMax - secondMin);
    }

    public static void main(String[] args) {
        // _31();
        // _32();
        // _33();
        // _34();
        // _35();
        // _36();
        // _37();
        // _38();
        // _39();
        _40();
    }
}