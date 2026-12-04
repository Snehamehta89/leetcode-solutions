class Solution {
    public long numberOfWays(String s) {

        long zero = 0, one = 0;
        long zeroOne = 0, oneZero = 0;
        long count = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '0') {
                count += oneZero;
                zero++;
                zeroOne += one;
            } 
            else {
                count += zeroOne;
                one++;
                oneZero += zero;
            }
        }

        return count;
    }
}