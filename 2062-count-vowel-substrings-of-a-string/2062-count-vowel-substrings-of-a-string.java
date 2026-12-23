
class Solution {

    public int countVowelSubstrings(String word) {

        int ans = 0;

        // First loop for starting position
        for (int i = 0; i < word.length(); i++) {

            int a = 0;
            int e = 0;
            int in = 0;
            int o = 0;
            int u = 0;

            // Second loop for ending position
            for (int j = i; j < word.length(); j++) {

                char ch = word.charAt(j);

                // Check if character is a vowel
                if (ch == 'a') {
                    a++;
                }
                else if (ch == 'e') {
                    e++;
                }
                else if (ch == 'i') {
                    in++;
                }
                else if (ch == 'o') {
                    o++;
                }
                else if (ch == 'u') {
                    u++;
                }
                else {

                    // If consonant found, stop
                    break;
                }

                // Check if all five vowels are present
                if (a > 0 && e > 0 && in > 0 &&
                    o > 0 && u > 0) {

                    ans++;
                }
            }
        }

        return ans;
    }
}
