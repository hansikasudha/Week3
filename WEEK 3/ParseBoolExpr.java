import java.util.ArrayDeque;
import java.util.Deque;

class ParseBoolExpr {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == ',') {
                continue;
            }
            if (ch != ')') {
                stack.push(ch);
                continue;
            }

            boolean hasTrue = false;
            boolean hasFalse = false;

            while (stack.peek() != '(') {
                char val = stack.pop();
                if (val == 't') {
                    hasTrue = true;
                } else if (val == 'f') {
                    hasFalse = true;
                }
            }

            // Pop '('
            stack.pop();
            // Pop operator ('!', '&', '|')
            char op = stack.pop();

            char result;
            if (op == '!') {
                result = hasTrue ? 'f' : 't';
            } else if (op == '&') {
                result = hasFalse ? 'f' : 't';
            } else {
                result = hasTrue ? 't' : 'f';
            }

            stack.push(result);
        }

        return stack.pop() == 't';
    }
}