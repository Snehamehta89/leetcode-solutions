
class Solution {
    public long smallestNumber(long num) {

        boolean neg = num < 0;

        char a[] = String.valueOf(Math.abs(num)).toCharArray();

        // Sort digits in ascending order
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    char temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }

        if (neg) {
            // Reverse for negative number
            for (int i = 0; i < a.length / 2; i++) {
                char temp = a[i];
                a[i] = a[a.length - 1 - i];
                a[a.length - 1 - i] = temp;
            }
        } else {
            // Move first non-zero digit to first position
            for (int i = 0; i < a.length; i++) {
                if (a[i] != '0') {
                    char temp = a[0];
                    a[0] = a[i];
                    a[i] = temp;
                    break;
                }
            }
        }

        long ans = Long.parseLong(new String(a));

        if (neg) {
            return -ans;
        }

        return ans;
    }
}
