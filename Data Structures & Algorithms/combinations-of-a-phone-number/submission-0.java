class Solution {
    // 1. Simple array map where index matches the digit
    private static final String[] MAP = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        // Edge case: return empty list if input is empty
        if (digits == null || digits.length() == 0) return result;
        
        backtrack(digits, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String digits, int index, StringBuilder sb, List<String> result) {
        // 2. Base Case: if current string length matches input length
        if (index == digits.length()) {
            result.add(sb.toString());
            return;
        }

        // 3. Get letters for the current digit
        String letters = MAP[digits.charAt(index) - '0'];

        // 4. Standard Backtracking: Choose, Explore, Un-choose
        for (char c : letters.toCharArray()) {
            sb.append(c);                          // Choose
            backtrack(digits, index + 1, sb, result); // Explore
            sb.deleteCharAt(sb.length() - 1);      // Un-choose (Backtrack)
        }
    }
}

