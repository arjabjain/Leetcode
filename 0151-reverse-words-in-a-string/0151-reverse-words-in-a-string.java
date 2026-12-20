
class Solution {
    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        int i = s.length() - 1;

        while (i >= 0) {

            // Skip spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }

            int j = i;

            // Find beginning of word
            while (j >= 0 && s.charAt(j) != ' ') {
                j--;
            }

            // Add space only between words
            if (ans.length() > 0) {
                ans.append(' ');
            }

            ans.append(s.substring(j + 1, i + 1));

            i = j;
        }

        return ans.toString();
    }
}
