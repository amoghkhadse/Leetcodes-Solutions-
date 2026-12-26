import java.util.*;

class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] arr = new boolean[101];

        // Toggle the bulbs
        for (int i = 0; i < bulbs.size(); i++) {

            int num = bulbs.get(i);

            if (arr[num] == false) {

                arr[num] = true;

            } else {

                arr[num] = false;
            }
        }

        // Store bulbs which are ON
        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {

            if (arr[i] == true) {

                ans.add(i);
            }
        }

        return ans;
    }
}