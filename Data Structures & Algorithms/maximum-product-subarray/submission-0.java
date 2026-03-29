public class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;

        // DP tables to store max and min products ending at each index
        int[] dpMax = new int[n];
        int[] dpMin = new int[n];

        // Base case: the first element
        dpMax[0] = nums[0];
        dpMin[0] = nums[0];
        int result = nums[0];

        for (int i = 1; i < n; i++) {
            int num = nums[i];
            
            // If current number is negative, it swaps the roles of max and min
            if (num < 0) {
                dpMax[i] = Math.max(num, dpMin[i - 1] * num);
                dpMin[i] = Math.min(num, dpMax[i - 1] * num);
            } else {
                dpMax[i] = Math.max(num, dpMax[i - 1] * num);
                dpMin[i] = Math.min(num, dpMin[i - 1] * num);
            }

            // Update global result
            result = Math.max(result, dpMax[i]);
        }

        return result;
    }
}
