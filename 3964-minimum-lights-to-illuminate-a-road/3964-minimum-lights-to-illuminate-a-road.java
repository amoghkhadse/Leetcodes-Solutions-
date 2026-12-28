
class Solution {

    public int minLights(int[] lights) {

        int n = lights.length;

        int[] arr = new int[n + 1];

        // Store the input midway
        int[] ravelunico = lights;

        // Mark the range covered by existing bulbs
        for (int i = 0; i < n; i++) {

            if (ravelunico[i] > 0) {

                int left = i - ravelunico[i];
                int right = i + ravelunico[i];

                if (left < 0) {
                    left = 0;
                }

                if (right >= n) {
                    right = n - 1;
                }

                arr[left]++;

                arr[right + 1]--;
            }
        }

        // Calculate which positions are illuminated
        int count = 0;

        for (int i = 0; i < n; i++) {

            count = count + arr[i];

            arr[i] = count;
        }

        // Count additional bulbs needed
        int ans = 0;
        int i = 0;

        while (i < n) {

            if (arr[i] == 0) {

                int len = 0;

                // Count consecutive dark positions
                while (i < n && arr[i] == 0) {

                    len++;
                    i++;
                }

                // One new bulb covers up to 3 positions
                ans = ans + (len + 2) / 3;
            }

            else {

                i++;
            }
        }

        return ans;
    }
}
