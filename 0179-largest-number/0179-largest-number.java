
import java.util.Arrays;

class Solution {
    public String largestNumber(int[] nums) {

        String arr[] = new String[nums.length];

        // Convert integers into strings
        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }

        // Sort based on concatenation
        Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));

        // If largest number is 0
        if (arr[0].equals("0")) {
            return "0";
        }

        // Join all strings
        String result = "";

        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
        }

        return result;
    }
}
