class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (stack.isEmpty()) 
                stack.push(s.charAt(i));

            else {
                int diff = Math.abs(s.charAt(i) - stack.peek());

                if ((diff == 1) || (diff == 25))
                    stack.pop();

                else stack.push(s.charAt(i));
            }
        }

        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty())
            sb.append(stack.pop());

        return sb.reverse().toString();
    }
}
