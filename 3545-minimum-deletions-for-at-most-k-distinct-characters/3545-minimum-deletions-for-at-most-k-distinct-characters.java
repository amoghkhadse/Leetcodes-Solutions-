
class Solution {

    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            freq[ch - 'a']++;
        }

        int count = 0;

        for (int i = 0; i < 26; i++) {

            if (freq[i] > 0) {
                count++;
            }
        }

        if (count <= k) {
            return 0;
        }

        int[] arr = new int[count];

        int index = 0;

        for (int i = 0; i < 26; i++) {

            if (freq[i] > 0) {

                arr[index] = freq[i];
                index++;
            }
        }

        for (int i = 0; i < count; i++) {

            for (int j = 0; j < count - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];

                    arr[j] = arr[j + 1];

                    arr[j + 1] = temp;
                }
            }
        }

        int ans = 0;

        for (int i = 0; i < count - k; i++) {

            ans = ans + arr[i];
        }

        return ans;
    }
}
