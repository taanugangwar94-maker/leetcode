
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        // Left array
        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Right array
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int result = Math.max(left[n - 2], right[1]) + 1;

        // Check every possible replacement
        for (int i = 1; i < n - 1; i++) {

            int gap = nums[i + 1] - nums[i - 1];

            int length = Math.max(left[i - 1], right[i + 1]) + 1;

            if (gap % 2 == 0) {
                int d = gap / 2;

                int l = 1;
                int r = 1;

                if (i > 1 && nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                length = Math.max(length, l + r + 1);
            }

            result = Math.max(result, length);
        }

        return result;
    }
}
