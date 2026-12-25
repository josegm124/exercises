/*
 * EXERCISE 1: Valid Palindrome
 *
 * Instructions:
 * Implement isPalindrome(String input). It returns true if the text reads
 * the same forward and backward, and false otherwise.
 *
 * - Consider only letters and digits.
 * - Ignore spaces, punctuation and letter case.
 * - A null input returns false.
 *
 * Example 1:
 *   Input:  "Anita lava la tina"
 *   Output: true
 *
 * Example 2:
 *   Input:  "Java Developer"
 *   Output: false
 */
public class Palindrome {

    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        // String cleanInput = cleanString(input);
        int left = 0, right = input.length() - 1;
        if (input.length() <= 1) {
            return true;
        } else {
            while (left < right) {
                char a = input.charAt(left);
                char b = input.charAt(right);
                if (!Character.isLetterOrDigit(a)) {
                    left++;
                    continue;
                }
                if (!Character.isLetterOrDigit(b)) {
                    right--;
                    continue;
                }
                if (Character.toLowerCase(a) != Character.toLowerCase(b)) {
                    return false;
                }
                left++;
                right--;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Anita lava la tina")); // expected: true
        System.out.println(isPalindrome("Java Developer")); // expected: false
        System.out.println(isPalindrome(null)); // false
        System.out.println(isPalindrome("")); // true
        System.out.println(isPalindrome("   ")); // true
        System.out.println(isPalindrome("12321")); // true
        System.out.println(isPalindrome("1a2")); // false
        System.out.println(isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(isPalindrome("ab")); // false
        System.out.println(isPalindrome(".,")); // true
    }
}
