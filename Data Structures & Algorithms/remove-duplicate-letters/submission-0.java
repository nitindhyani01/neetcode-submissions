class Solution {
    public String removeDuplicateLetters(String s) {
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        boolean[] seen = new boolean[26];
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int idx = c - 'a';

            if (seen[idx]) {
                continue;
            }

            while (stack.length() > 0
                    && stack.charAt(stack.length() - 1) > c
                    && lastIndex[stack.charAt(stack.length() - 1) - 'a'] > i) {
                char removed = stack.charAt(stack.length() - 1);
                stack.deleteCharAt(stack.length() - 1);
                seen[removed - 'a'] = false;
            }

            stack.append(c);
            seen[idx] = true;
        }
        return stack.toString();
    }
}