
import java.util.*;

class Solution {

    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {

        // Find the maximum number of candies
        int max = candies[0];

        for (int i = 0; i < candies.length; i++) {

            if (candies[i] > max) {

                max = candies[i];
            }
        }

        // Store the answers
        List<Boolean> list = new ArrayList<>();

        // Check every kid
        for (int i = 0; i < candies.length; i++) {

            if (candies[i] + extraCandies >= max) {

                list.add(true);

            } else {

                list.add(false);
            }
        }

        return list;
    }
}
