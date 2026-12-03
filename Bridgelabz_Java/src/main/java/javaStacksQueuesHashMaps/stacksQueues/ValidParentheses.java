package javaStacksQueuesHashMaps.stacksQueues;

import java.util.Stack;

/**
 * Problem 6 (Check for Balanced Parentheses)
 * Use a stack to check whether every opening bracket
 * has a matching closing bracket in the correct order.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class ValidParentheses {

    public static boolean isValid(String expression) {
        Stack<Character> brackets = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char current = expression.charAt(i);

            if (current == '(' || current == '[' || current == '{') {
                brackets.push(current);
            } else if (current == ')' || current == ']' || current == '}') {
                if (brackets.isEmpty()) {
                    return false;
                }

                char opening = brackets.pop();
                if ((current == ')' && opening != '(')
                        || (current == ']' && opening != '[')
                        || (current == '}' && opening != '{')) {
                    return false;
                }
            }
        }

        return brackets.isEmpty();
    }

    public static void main(String[] args) {
        String expression = "{[()]}";

        System.out.println("Expression: " + expression);
        System.out.println("Balanced: " + isValid(expression));
    }
}
