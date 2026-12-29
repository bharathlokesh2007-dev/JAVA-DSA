
class main1 {
    public static void main(String[] args) {
        int arr[] = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int sum = 0;

        for (int i = 0; i < k; i++)
            sum += arr[i];

        int max = sum;

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i-k] + arr[i];
            max = Math.max(max, sum);
        }

        System.out.println(max);
    }
}


class main2 {
    public static void main(String[] args) {
        int arr[] = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int sum = 0;

        for (int i = 0; i < k; i++)
            sum += arr[i];

        int min = sum;

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i-k] + arr[i];
            min = Math.min(min, sum);
        }

        System.out.println(min);
    }
}


class main3 {
    public static void main(String[] args) {
        int arr[] = {1, 3, 2, 6, -1, 4, 1, 8, 2};
        int k = 5;
        int sum = 0;

        for (int i = 0; i < k; i++)
            sum += arr[i];

        System.out.println((double) sum / k);

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i-k] + arr[i];
            System.out.println((double) sum / k);
        }
    }
}


class main4 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 2, 1, 4};
        int k = 3;
        int target = 6;
        int sum = 0;
        int count = 0;

        for (int i = 0; i < k; i++)
            sum += arr[i];

        if (sum == target)
            count++;

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i-k] + arr[i];

            if (sum == target)
                count++;
        }

        System.out.println(count);
    }
}


class main5 {
    public static void main(String[] args) {
        int arr[] = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        for (int i = 0; i <= arr.length-k; i++) {
            int j;

            for (j = i; j < i+k; j++) {
                if (arr[j] < 0) {
                    System.out.println(arr[j]);
                    break;
                }
            }

            if (j == i+k)
                System.out.println(0);
        }
    }
}


class main6 {
    public static void main(String[] args) {
        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        for (int i = 0; i <= arr.length-k; i++) {
            int max = arr[i];

            for (int j = i; j < i+k; j++)
                max = Math.max(max, arr[j]);

            System.out.println(max);
        }
    }
}


class main7 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;

        for (int i = 0; i <= arr.length-k; i++) {
            int count = 0;

            for (int j = i; j < i+k; j++) {
                boolean found = false;

                for (int p = i; p < j; p++) {
                    if (arr[j] == arr[p]) {
                        found = true;
                        break;
                    }
                }

                if (!found)
                    count++;
            }

            System.out.println(count);
        }
    }
}


class main8 {
    public static void main(String[] args) {
        String s = "abciiidef";
        int k = 3;
        int count = 0;

        for (int i = 0; i < k; i++) {
            if ("aeiou".indexOf(s.charAt(i)) != -1)
                count++;
        }

        int max = count;

        for (int i = k; i < s.length(); i++) {
            if ("aeiou".indexOf(s.charAt(i-k)) != -1)
                count--;

            if ("aeiou".indexOf(s.charAt(i)) != -1)
                count++;

            max = Math.max(max, count);
        }

        System.out.println(max);
    }
}


class main9 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 1, 0, 1, 1, 0};
        int k = 4;
        int left = 0;
        int sum = 0;
        int max = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (sum > k) {
                sum -= arr[left];
                left++;
            }

            max = Math.max(max, right-left+1);
        }

        System.out.println(max);
    }
}


class main10 {
    public static void main(String[] args) {
        int arr[] = {2, 3, 1, 2, 4, 3};
        int k = 7;
        int left = 0;
        int sum = 0;
        int min = arr.length+1;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (sum >= k) {
                min = Math.min(min, right-left+1);
                sum -= arr[left];
                left++;
            }
        }

        System.out.println(min == arr.length+1 ? 0 : min);
    }
}


class main11 {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int freq[] = new int[256];
        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            freq[ch]++;

            while (freq[ch] > 1) {
                freq[s.charAt(left)]--;
                left++;
            }

            max = Math.max(max, right-left+1);
        }

        System.out.println(max);
    }
}


class main12 {
    public static void main(String[] args) {
        String s = "eceba";
        int k = 2;
        int freq[] = new int[256];
        int left = 0;
        int distinct = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (freq[ch] == 0)
                distinct++;

            freq[ch]++;

            while (distinct > k) {
                char old = s.charAt(left);
                freq[old]--;

                if (freq[old] == 0)
                    distinct--;

                left++;
            }

            max = Math.max(max, right-left+1);
        }

        System.out.println(max);
    }
}


class main13 {
    public static void main(String[] args) {
        String s = "aabacbebebe";
        int k = 3;
        int freq[] = new int[256];
        int left = 0;
        int distinct = 0;
        int max = -1;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (freq[ch] == 0)
                distinct++;

            freq[ch]++;

            while (distinct > k) {
                char old = s.charAt(left);
                freq[old]--;

                if (freq[old] == 0)
                    distinct--;

                left++;
            }

            if (distinct == k)
                max = Math.max(max, right-left+1);
        }

        System.out.println(max);
    }
}


class main14 {
    public static void main(String[] args) {
        int arr[] = {1, 0, 1, 1, 0, 0, 1, 1};
        int k = 2;
        int left = 0;
        int zeros = 0;
        int max = 0;

        for (int right = 0; right < arr.length; right++) {
            if (arr[right] == 0)
                zeros++;

            while (zeros > k) {
                if (arr[left] == 0)
                    zeros--;

                left++;
            }

            max = Math.max(max, right-left+1);
        }

        System.out.println(max);
    }
}


class main15 {
    public static void main(String[] args) {
        int arr[] = {10, 5, 2, 6};
        int k = 100;
        int left = 0;
        long product = 1;
        int count = 0;

        if (k <= 1) {
            System.out.println(0);
            return;
        }

        for (int right = 0; right < arr.length; right++) {
            product *= arr[right];

            while (product >= k) {
                product /= arr[left];
                left++;
            }

            count += right-left+1;
        }

        System.out.println(count);
    }
}


class main16 {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";

        int freq[] = new int[256];

        for (int i = 0; i < t.length(); i++)
            freq[t.charAt(i)]++;

        int left = 0;
        int count = 0;
        int min = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (freq[ch] > 0)
                count++;

            freq[ch]--;

            while (count == t.length()) {
                if (right-left+1 < min) {
                    min = right-left+1;
                    start = left;
                }

                char old = s.charAt(left);
                freq[old]++;

                if (freq[old] > 0)
                    count--;

                left++;
            }
        }

        if (min == Integer.MAX_VALUE)
            System.out.println("");
        else
            System.out.println(s.substring(start, start+min));
    }
}
