class CountOfAtoms {
    public String countOfAtoms(String formula) {
        int n = formula.length();
        java.util.Deque<java.util.Map<String, Integer>> stack = new java.util.ArrayDeque<>();
        stack.push(new java.util.HashMap<>());

        int i = 0;
        while (i < n) {
            char ch = formula.charAt(i);

            if (ch == '(') {
                stack.push(new java.util.HashMap<>());
                i++;
            } else if (ch == ')') {
                java.util.Map<String, Integer> inner = stack.pop();
                i++;

                int mult = 0;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    mult = mult * 10 + (formula.charAt(i) - '0');
                    i++;
                }
                if (mult == 0) {
                    mult = 1;
                }

                java.util.Map<String, Integer> current = stack.peek();
                for (java.util.Map.Entry<String, Integer> entry : inner.entrySet()) {
                    current.put(
                        entry.getKey(),
                        current.getOrDefault(entry.getKey(), 0) + entry.getValue() * mult
                    );
                }
            } else {
                int start = i;
                i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }
                String atom = formula.substring(start, i);

                int count = 0;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    count = count * 10 + (formula.charAt(i) - '0');
                    i++;
                }
                if (count == 0) {
                    count = 1;
                }

                java.util.Map<String, Integer> current = stack.peek();
                current.put(atom, current.getOrDefault(atom, 0) + count);
            }
        }

        java.util.TreeMap<String, Integer> sorted = new java.util.TreeMap<>(stack.pop());
        StringBuilder sb = new StringBuilder();
        for (java.util.Map.Entry<String, Integer> entry : sorted.entrySet()) {
            sb.append(entry.getKey());
            if (entry.getValue() > 1) {
                sb.append(entry.getValue());
            }
        }
        return sb.toString();
    }
}