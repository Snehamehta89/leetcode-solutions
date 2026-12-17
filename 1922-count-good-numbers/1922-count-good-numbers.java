
class Solution {
    public int countGoodNumbers(long n) {
        long mod = 1000000007;

        long even = (n + 1) / 2;
        long odd = n / 2;

        long a = power(5, even, mod);
        long b = power(4, odd, mod);

        return (int) ((a * b) % mod);
    }

    public long power(long base, long exp, long mod) {
        long ans = 1;

        while (exp > 0) {
            if (exp % 2 == 1) {
                ans = (ans * base) % mod;
            }

            base = (base * base) % mod;
            exp = exp / 2;
        }

        return ans;
    }
}
