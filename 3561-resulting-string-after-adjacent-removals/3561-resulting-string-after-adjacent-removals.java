 import java.util.*;

class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!stack.isEmpty()) {

                int diff = Math.abs(ch - stack.peek());

                if (diff == 1 || diff == 25) {

                    stack.pop();
                    continue;
                }
            }

            stack.push(ch);
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : stack) {
            ans.append(ch);
        }

        return ans.toString();
    }
}