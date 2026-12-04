public class _41to50 {
    public static void _41() {

    }

    public static void _42() {
        int n = 10;
        int a = 0;
        int b = 1;
        int c;
        for (int i = 0; i < n; i++) {
            System.out.print(a + ", ");
            c = a + b;
            a = b;
            b = c;
        }
    }

    public static void _43() {
        int arr[] = { 1, 2, 3, 4 };
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void _44() {
        String s = "geeksforgeeks";
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'f') {
                count++;
            }
        }
        System.out.println(count);
    }

    public static void _45() {
        String s = "abcabcabc";
        int freq[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int confirmFreq = freq[s.charAt(0) - 'a'];
        for (int i = 0; i < s.length(); i++) {
            if (!(freq[s.charAt(i) - 'a'] == confirmFreq || freq[s.charAt(i) - 'a'] == 0)) {
                System.out.println("false");
                return;
            }
        }
        System.out.println("true");
    }

    public static void _46() {
        // count consecutive
        int arr[] = { 1, 94, 93, 1000, 5, 92, 78 };
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        int count = 1;
        int max = 1;

        // 1 5 78 92 93 94 1000
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i + 1] - arr[i] == 1) {
                count++;
                max = Math.max(max, count);
            } else if (arr[i + 1] != arr[i]) {
                count = 1;
            }
        }

        System.out.println(max);
    }

    public static void _47() {
        int[] arr = { 2, 3, -8, 7, -1, 2, 3 };
        int max = arr[0];
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum > max) {
                max = sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        System.out.println(max);
    }

    public static void _48() {
        int a[] = { 7, 2, 5, 9 };
        int b[] = { 5, 9, 3, 7, 8 };
        int merge[] = new int[a.length + b.length];
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            if (!isDuplicate(merge, a[i], index)) {
                merge[index++] = a[i];
            } else {
                merge[index++] = 0;
            }
        }
        for (int i = 0; i < b.length; i++) {
            if (!isDuplicate(merge, b[i], index)) {
                merge[index++] = b[i];
            } else {
                merge[index++] = 0;
            }
        }

        for (int i = 0; i < merge.length; i++) {
            System.out.print(merge[i] + " ");
        }
    }

    public static boolean isDuplicate(int[] merge, int element, int index) {
        if (element == 0) {
            return false;
        }
        for (int j = 0; j < index; j++) {
            if (merge[j] == element) {
                return true;
            }
        }
        return false;
    }

    public static void _49() {
        int[][] arr = {
                { 1, 2, 3, 4 },
                { 4, 3, 2, 1 },
                { 7, 8, 9, 6 },
                { 6, 5, 4, 3 }
        };
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < arr.length; i++) {
            sum1 += arr[i][i];
        }
        for (int j = 0; j < arr.length; j++) {
            sum2 += arr[j][arr.length - j - 1];
        }
        System.out.println(sum1 + " " + sum2);
    }

    public static void _50() {
        String s = "geeks for geeks";
        int vowel = 0;
        int consonant = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o'
                    || s.charAt(i) == 'u' || s.charAt(i) == 'A' || s.charAt(i) == 'E' || s.charAt(i) == 'I'
                    || s.charAt(i) == 'O' || s.charAt(i) == 'U') {
                vowel++;
            } else if (s.charAt(i) != ' ') {
                consonant++;
            }
        }
        System.out.println(consonant);
        System.out.println(vowel);
    }

    public static void main(String[] args) {
        // _41();
        // _42();
        // _43();
        // _44();
        // _45(); // remaining
        // _46();
        // _47();
        // _48();
        // _49();
        // _50();
    }
}