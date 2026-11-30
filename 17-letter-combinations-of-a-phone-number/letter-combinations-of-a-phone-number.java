import java.util.ArrayList;
import java.util.List;

class Solution {

    // Line 1: Phone keypad mapping
    private static final String[] KEYS = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {

        // Line 2: Store final combinations
        List<String> result = new ArrayList<>();

        // Line 3: Check empty input
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        // Line 4: Build current combination
        StringBuilder path = new StringBuilder();

        // Line 5: Start recursion from index 0
        backtrack(digits, 0, path, result);

        // Line 6: Return all combinations
        return result;
    }

    private void backtrack(
            String digits,
            int index,
            StringBuilder path,
            List<String> result) {

        // Line 7: Base condition
        if (index == digits.length()) {
            result.add(path.toString());
            return;
        }

        // Line 8: Get current digit
        int digit = digits.charAt(index) - '0';

        // Line 9: Get corresponding letters
        String letters = KEYS[digit];

        // Line 10: Iterate through available letters
        for (int i = 0; i < letters.length(); i++) {

            // Line 11: Get current letter
            char letter = letters.charAt(i);

            // Line 12: Add letter to path
            path.append(letter);

            // Line 13: Process next digit
            backtrack(digits, index + 1, path, result);

            // Line 14: Remove last added letter
            path.deleteCharAt(path.length() - 1);
        }
    }
}