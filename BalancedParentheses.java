/*
 * EXERCISE 5: Balanced Parentheses
 *
 * Instructions:
 * Implement isBalanced. It returns true if every bracket is closed by the
 * same type of bracket, in the correct order.
 *
 * - The input contains only these characters: ( ) [ ] { }
 * - An empty string returns true.
 * - A null input returns false.
 *
 * Example 1:
 *   Input:  "{[()]}"
 *   Output: true
 *
 * Example 2:
 *   Input:  "([)]"
 *   Output: false
 */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class BalancedParentheses {

    public static boolean isBalanced(String input) {
        if (input == null) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        List<Character> open = List.of('[', '{', '(');
        List<Character> close = List.of(']', '}', ')');
        for (char c : input.toCharArray()) {
            if (open.contains(c)) {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char last = stack.pop();
                if(open.indexOf(last) != close.indexOf(c) ){
                    return false;
                }
            }
        }
        return stack.isEmpty(); 
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("((("));  // false
        System.out.println(isBalanced(")"));    // false
        System.out.println(isBalanced(""));     // true
        System.out.println(isBalanced(null));   // false
        System.out.println(isBalanced("{[()]}")); // true
        System.out.println(isBalanced("([)]"));   // false
    }
}