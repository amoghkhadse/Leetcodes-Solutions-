
import java.util.*;

class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        ArrayList<Integer> current = new ArrayList<>();

        findCombination(candidates, target, 0, current);

        return result;
    }

    public void findCombination(int[] candidates, int target, int start, ArrayList<Integer> current) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }


        if (target < 0) {
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            current.add(candidates[i]);


            findCombination(candidates, target - candidates[i], i, current);

            current.remove(current.size() - 1);
        }
    }
}
