
import java.util.*;

class Solution {

    public int thirdMax(int[] nums) {

        // Sort the array
        Arrays.sort(nums);

        // Start from the last element
        int count = 1;

        int max = nums[nums.length - 1];

        int previous = max;

        // Check from right to left
        for (int i = nums.length - 2; i >= 0; i--) {

            // Skip duplicate numbers
            if (nums[i] != previous) {

                count++;

                previous = nums[i];

                // If third distinct number is found
                if (count == 3) {

                    return nums[i];
                }
            }
        }

        // If less than 3 distinct numbers
        return max;
    }
}
