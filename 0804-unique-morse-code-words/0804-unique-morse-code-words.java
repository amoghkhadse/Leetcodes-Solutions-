
import java.util.*;

class Solution {

    public int uniqueMorseRepresentations(String[] words) {

        // Store Morse codes of all 26 letters
        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".", "..-.",
            "--.", "....", "..", ".---", "-.-", ".-..",
            "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-",
            "-.--", "--.."
        };

        // Store unique Morse codes
        ArrayList<String> list = new ArrayList<>();

        // Go through every word
        for (int i = 0; i < words.length; i++) {

            String code = "";

            // Convert every letter into Morse code
            for (int j = 0; j < words[i].length(); j++) {

                char ch = words[i].charAt(j);

                int index = ch - 'a';

                code = code + morse[index];
            }

            // Check if code already exists
            if (list.contains(code) == false) {

                list.add(code);
            }
        }

        return list.size();
    }
}
