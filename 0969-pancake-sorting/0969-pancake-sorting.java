import java.util.*;

class Solution {
    public List<Integer> pancakeSort(int[] arr) {

        List<Integer> ans = new ArrayList<>();

        for (int size = arr.length; size > 1; size--) {

            int maxIndex = 0;

            // Find maximum element
            for (int i = 1; i < size; i++) {
                if (arr[i] > arr[maxIndex]) {
                    maxIndex = i;
                }
            }

            // If maximum is already at correct position
            if (maxIndex == size - 1) {
                continue;
            }

            // First flip: bring maximum to first position
            if (maxIndex != 0) {
                reverse(arr, maxIndex + 1);
                ans.add(maxIndex + 1);
            }

            // Second flip: bring maximum to correct position
            reverse(arr, size);
            ans.add(size);
        }

        return ans;
    }

    // Reverse first k elements
    void reverse(int[] arr, int k) {

        int start = 0;
        int end = k - 1;

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
}