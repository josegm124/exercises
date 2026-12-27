import java.util.*;

/*
 * EXERCISE 4: Two Sum
 *
 * Instructions:
 * Implement twoSum. It returns the indices of the two numbers that add up
 * to target.
 *
 * - You can't use the same element twice.
 * - There is at most one solution.
 * - If there is no solution or nums is null, return an empty array.
 *
 * Example 1:
 *   Input:  nums = [2, 7, 11, 15], target = 9
 *   Output: [0, 1]
 *
 * Example 2:
 *   Input:  nums = [3, 2, 4], target = 6
 *   Output: [1, 2]
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        if (nums == null) {
            return new int[] {};
        } else {
            Map<Integer, Integer> result = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                int dif = target - nums[i];
                if (result.containsKey(dif)) {
                    return new int[] {result.get(dif), i};
                } else {
                    result.put(nums[i], i);
                }

            }
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));      // [1, 2]
        System.out.println(Arrays.toString(twoSum(new int[]{5}, 5)));     // []
        System.out.println(Arrays.toString(twoSum(new int[]{3, 3}, 6)));  // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{1, 2}, 10))); // []
    }
}