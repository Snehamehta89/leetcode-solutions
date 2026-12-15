
import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        findCombination(candidates, target, 0, new ArrayList<>(), result);

        return result;
    }

    public void findCombination(int[] candidates, int target, int index,
                                List<Integer> current,
                                List<List<Integer>> result) {

        // Target becomes 0: combination found
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Target becomes negative: invalid combination
        if (target < 0) {
            return;
        }

        // Check all candidates
        for (int i = index; i < candidates.length; i++) {

            current.add(candidates[i]);

            // Same number can be used again
            findCombination(candidates, target - candidates[i],
                            i, current, result);

            // Remove last element (backtracking)
            current.remove(current.size() - 1);
        }
    }
}
