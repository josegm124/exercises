/*
 * EXERCISE 6: Binary Search
 *
 * Instructions:
 * Implement binarySearch. It returns the index of target in a sorted array.
 *
 * - The array is sorted in ascending order, with no duplicates.
 * - If target is not found or nums is null, return -1.
 * - Your solution must run in O(log n).
 *
 * Example 1:
 *   Input:  nums = [1, 3, 5, 7, 9, 11], target = 7
 *   Output: 3
 *
 * Example 2:
 *   Input:  nums = [1, 3, 5, 7, 9, 11], target = 4
 *   Output: -1
 */
public class BinarySearch {

    public static int binarySearch(int[] nums, int target) {
        if (nums == null) {
            return -1;
        }
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int midle = left + (right - left) / 2;
            if (nums[midle] == target) {
                return midle;
            } else if (nums[midle] < target) {
                left = midle+1;
            } else {
                right = midle-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 3, 5, 7, 9, 11 };
        System.out.println(binarySearch(nums, 7)); // 3
        System.out.println(binarySearch(nums, 4)); // -1
        System.out.println(binarySearch(nums, 1));            // 0
        System.out.println(binarySearch(nums, 11));           // 5
        System.out.println(binarySearch(new int[]{5}, 3));    // -1
        System.out.println(binarySearch(new int[]{}, 1));     // -1
    }
}
