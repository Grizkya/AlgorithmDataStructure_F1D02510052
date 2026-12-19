public class InfixToPostfix {
    private static int precedence(char op) {
        switch (op) {
            case '^': return 3;
            case '*':
            case '/':
            case '%': return 2;
            case '+':
            case '-': return 1;
            default:  return -1;
        }
    }

    private static boolean isOperator(char c) {
        return precedence(c) > 0;
    }

    private static boolean isRightAssociative(char op) {
        return op == '^';
    }

    public static String convert(String infix) {
        Stack stack = new Stack();
        StringBuilder out = new StringBuilder();
        int i = 0;

        while (i < infix.length()) {
            char c = infix.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isLetterOrDigit(c)) {
                int start = i;
                while (i < infix.length() && Character.isLetterOrDigit(infix.charAt(i))) i++;
                out.append(infix, start, i).append(' ');
            } else if (c == '(') {
                stack.push(c);
                i++;
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    out.append((char) stack.pop()).append(' ');
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Kurung tidak seimbang: " + infix);
                }
                stack.pop();
                i++;
            } else if (isOperator(c)) {
                while (!stack.isEmpty() && stack.peek() != '(' && (precedence((char) stack.peek()) > precedence(c) || (precedence((char) stack.peek()) == precedence(c) && !isRightAssociative(c)))) {
                    out.append((char) stack.pop()).append(' ');
                }
                stack.push(c);
                i++;
            } else {
                throw new IllegalArgumentException("Karakter tidak dikenal: '" + c + "'");
            }
        }

        while (!stack.isEmpty()) {
            char top = (char) stack.pop();
            if (top == '(') {
                throw new IllegalArgumentException("Kurung tidak seimbang: " + infix);
            }
            out.append(top).append(' ');
        }
        return out.toString().trim();
    }

    public static void main(String[] args) {
        System.out.println("=== INFIX KE POSTFIX ===");
        String[] ekspresi = {
            "A + B * C",
            "(A + B) * C",
            "A + B * C - D / E",
            "A ^ B ^ C",
            "(A + B) * (C - D) / E",
            "12 + 34 * 5"
        };
        for (String e : ekspresi) {
            System.out.printf("Infix  : %s%nPostfix: %s%n%n", e, InfixToPostfix.convert(e));
        }
    }
}

