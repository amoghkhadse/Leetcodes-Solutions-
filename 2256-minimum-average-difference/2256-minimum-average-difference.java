
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Step 1: Calculate total sum of array
        for (int i = 0; i < n; i++) {
            totalSum = totalSum + nums[i];
        }

        long leftSum = 0;

        long minDifference = Long.MAX_VALUE;

        int answer = 0;

        // Step 2: Check every index
        for (int i = 0; i < n; i++) {

            // Add current element to left sum
            leftSum = leftSum + nums[i];

            // Calculate left average
            long leftAverage = leftSum / (i + 1);

            // Calculate right sum
            long rightSum = totalSum - leftSum;

            long rightAverage = 0;

            // If right side has elements
            if (i != n - 1) {
                rightAverage = rightSum / (n - i - 1);
            }

            // Calculate absolute difference
            long difference = Math.abs(leftAverage - rightAverage);

            // Check minimum difference
            if (difference < minDifference) {

                minDifference = difference;

                answer = i;
            }
        }

        return answer;
    }
}
