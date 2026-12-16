import java.util.Arrays;

/**
 * LeetCode 2966: Divide Array Into Arrays With Max Difference
 * Problem Link: https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/
 *
 * Approach:
 * Sort the array in ascending order and group consecutive triplets.
 * Sorting ensures adjacent elements have the smallest possible spread,
 * minimizing (max - min) for each subarray of size 3. If any triplet has
 * (nums[i + 2] - nums[i] > k), return an empty 2D array.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1) auxiliary space (excluding output array)
 */
class Solution {

    public static int[][] divideArray(int[] nums, int k) {
        if (nums.length % 3 != 0) {
            return new int[0][0];
        }

        Arrays.sort(nums);
        int[][] result = new int[nums.length / 3][3];
        int row = 0;

        for (int i = 0; i < nums.length; i += 3) {
            if (nums[i + 2] - nums[i] > k) {
                return new int[0][0];
            }
            result[row][0] = nums[i];
            result[row][1] = nums[i + 1];
            result[row][2] = nums[i + 2];
            row++;
        }

        return result;
    }

    public static void main(String[] args) {
        // Test Case 1: Valid partition
        int[] nums1 = {1, 3, 4, 8, 7, 9, 3, 5, 1};
        System.out.println(Arrays.deepToString(divideArray(nums1, 2)));
        // Output: [[1, 1, 3], [3, 4, 5], [7, 8, 9]]

        // Test Case 2: Impossible partition
        int[] nums2 = {2, 4, 2, 2, 5, 2};
        System.out.println(Arrays.deepToString(divideArray(nums2, 2)));
        // Output: []

        // Test Case 3: Single valid triplet
        int[] nums3 = {4, 2, 9};
        System.out.println(Arrays.deepToString(divideArray(nums3, 7)));
        // Output: [[2, 4, 9]]
    }
}
