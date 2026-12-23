
import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {

        //  Sort intervals by starting value
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // store
        ArrayList<int[]> list = new ArrayList<>();

        // interval
        int start = intervals[0][0];
        int end = intervals[0][1];

        // Traverse remaining intervals
        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] <= end) {

                // merge intervals
                end = Math.max(end, intervals[i][1]);

            } else {

                // add previous interval
                list.add(new int[]{start, end});

                // Update current interval
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        // Step 5: Add last interval
        list.add(new int[]{start, end});

        // Convert ArrayList into 2D array
        return list.toArray(new int[list.size()][]);
    }
}
