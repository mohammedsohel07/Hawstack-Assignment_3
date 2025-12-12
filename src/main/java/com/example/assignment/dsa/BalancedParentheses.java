package com.example.assignment.dsa;

import java.util.Stack;

public class BalancedParentheses {
    public static boolean isBalanced(String s) {
        if (s == null || s.isEmpty()) return true;
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(c);
            else if (c == ')') {
                if (stack.isEmpty()) return false;
                stack.pop();
            } else {
                // ignore other characters
            }
        }
        return stack.isEmpty();
    }
}
