
import java.util.*;

class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> ans = new ArrayList<>();

        if (digits.length() == 0) {
            return ans;
        }

        String[] mapping = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        solve(digits, 0, "", ans, mapping);

        return ans;
    }

    public void solve(String digits, int index,
                      String current, List<String> ans,
                      String[] mapping) {

        // Base case
        if (index == digits.length()) {
            ans.add(current);
            return;
        }

        // Get letters for current digit
        int digit = digits.charAt(index) - '0';

        String letters = mapping[digit];

        // Try every possible letter
        for (int i = 0; i < letters.length(); i++) {

            char ch = letters.charAt(i);

            solve(digits, index + 1,
                  current + ch, ans, mapping);
        }
    }
}
