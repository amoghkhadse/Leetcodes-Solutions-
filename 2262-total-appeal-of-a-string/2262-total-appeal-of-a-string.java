
class Solution {

    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];

        // Initially all characters have index -1
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long ans = 0;

        // Go through every character
        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            int index = ch - 'a';

            // Calculate contribution
            int left = i - last[index];

            int right = n - i;

            ans = ans + (long) left * right;

            // Update last occurrence
            last[index] = i;
        }

        return ans;
    }
}
