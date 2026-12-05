class Solution {
    public String resultingString(String s) {
        int n = s.length();

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!stack.isEmpty() && ((stack.peek() == (s.charAt(i) + 1)) || (stack.peek() == s.charAt(i) - 1)
                    || (stack.peek() == 'z' && s.charAt(i) == 'a') || (stack.peek() == 'a' && s.charAt(i) == 'z'))) {
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }
        }

        StringBuilder result = new StringBuilder("");

        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.reverse().toString();
    }
}
