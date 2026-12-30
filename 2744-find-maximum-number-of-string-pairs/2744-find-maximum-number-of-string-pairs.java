
class Solution {

    public int maximumNumberOfStringPairs(String[] words) {

        int count = 0;

        // Check every word
        for (int i = 0; i < words.length; i++) {

            // Check the words after current word
            for (int j = i + 1; j < words.length; j++) {

                // Check if both words are reverse
                if (words[i].charAt(0) == words[j].charAt(1) &&
                    words[i].charAt(1) == words[j].charAt(0)) {

                    count++;

                    break;
                }
            }
        }

        return count;
    }
}
