class Time {
    int second;
    int min;
    int hour;

    public Time(int hour, int min, int second) {
        this.hour = hour;
        this.min = min;
        this.second = second;
    }

    public void addSeconds(int sec) {
        second += sec;

        min += second / 60;
        second %= 60;

        hour += min / 60;
        min %= 60;

        System.out.println(hour + ":" + min + ":" + second);

    }

    public void subtractSeconds(int sec) {
        second -= sec;

        while (second < 0) {
            second += 60;
            min--;
        }
        while (min < 0) {
            min += 60;
            hour--;
        }
        System.out.println(hour + ":" + min + ":" + second);
    }
}

public class _1to10 {

    public static void _01() {
        int arr[] = { 1, 2, 2, 2, 3, 2, 4, 2 };
        int len = arr.length;
        int freqArr[] = new int[1000]; // assuming there are numbers between 1 to 1000
        int uniqueCount = 0;
        for (int i = 0; i < len; i++) {
            if (freqArr[arr[i]] == 0) {
                uniqueCount++;
            }
            freqArr[arr[i]]++;
        }
        for (int i = 0; i < 1000; i++) {
            if (freqArr[i] > uniqueCount) {
                System.err.println(i);
            }
        }
    }

    public static void _02() {
        int arr[] = { 5, 3, 6, 2, 7, 4, 9 };
        int max = arr[0];
        int second_max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                second_max = max;
                max = arr[i];
            } else if (arr[i] > second_max && arr[i] != max) {
                second_max = arr[i];
            }
        }
        int min = arr[0];
        int second_min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                second_min = min;
                min = arr[i];
            } else if (arr[i] < second_min && arr[i] != min) {
                second_min = arr[i];
            }
        }
        System.out.println(max);
        System.out.println(second_max);
        System.out.println(min);
        System.out.println(second_min);
    }

    public static void _04() {
        String arr[] = { "600:Electronics", "350:Sports", "250:Beauty", "150:Books" };
        int k = 1;
        int n = 3;

        String[] category = new String[arr.length];
        int[] price = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            String[] parts = arr[i].split(":");
            price[i] = Integer.parseInt(parts[0]);
            category[i] = parts[1];
        }

        // sorting on price in descending
        for (int i = 0; i < price.length - 1; i++) {
            for (int j = 0; j < price.length - i - 1; j++) {
                if (price[j] < price[j + 1]) {

                    int tempPrice = price[j];
                    price[j] = price[j + 1];
                    price[j + 1] = tempPrice;

                    String tempCategory = category[j];
                    category[j] = category[j + 1];
                    category[j + 1] = tempCategory;
                }
            }
        }
        int sum = 0;
        int count = 0;
        int i = 0;
        while (i < price.length && count < n) {
            String currentCategory = category[i];
            int taken = 0;
            while (i < price.length && category[i].equals(currentCategory) && taken < k && count < n) {
                sum += price[i];
                i++;
                taken++;
                count++;
            }
            // skip if required amount of category is taken i.e. taken > k
            while (i < price.length && category[i].equals(currentCategory)) {
                i++;
            }
        }
        System.out.println(sum);
    }

    public static void _05() {

        String[] sentences = {
                "I love my pet",
                "A car ran fast",
                "He bought a hat",
                "The cat sat on the mat"
        };

        String target = "cat";
        int[] score = new int[sentences.length];

        for (int i = 0; i < sentences.length; i++) {
            String[] words = sentences[i].split(" ");
            int total = 0;

            for (String word : words) {
                if (word.length() != target.length())
                    continue;
                int match = 0;
                for (int j = 0; j < target.length(); j++) {
                    if (word.charAt(j) == target.charAt(j)) {
                        match++;
                    }
                }
                total += match;
            }
            score[i] = total;
        }
        for (int i = 0; i < score.length - 1; i++) {
            for (int j = 0; j < score.length - i - 1; j++) {

                if (score[j] < score[j + 1]) {

                    int temp = score[j];
                    score[j] = score[j + 1];
                    score[j + 1] = temp;

                    String s = sentences[j];
                    sentences[j] = sentences[j + 1];
                    sentences[j + 1] = s;
                }
            }
        }

        for (String s : sentences)
            System.out.print(s + " ");

    }

    public static void _06() {
        // harmonic
    }

    public static void _07() {

        String s1 = "listen";
        String s2 = "silent";

        if (s1.length() != s2.length()) {
            System.out.println("not simqual");
            return;
        }
        int[] freq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        // Check if all frequencies are zero because they are decreased while traversing
        // in other string
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                System.out.println("strings are not simqual");
                return;
            }
        }
        System.out.println("strings are simqual");
    }

    public static void _08() {
        // coin change
    }

    public static void _09() {
        // brackets
    }

    public static void _10() {
        // Rotate matrix
        int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 } };
        int[][] newarr = new int[arr[0].length][arr.length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                newarr[j][arr.length - i - 1] = arr[i][j];
            }
        }
        for (int i = 0; i < newarr.length; i++) {
            for (int j = 0; j < newarr[0].length; j++) {
                System.out.print(newarr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // _01();
        // _02();
        // _03();
        // Time t = new Time(3, 35, 10);
        // // t.addSeconds(120);
        // t.subtractSeconds(12);
        // _04();
        // _05();
        // _07();
        // _10();
    }
}