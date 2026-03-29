class Solution {
public int search(int[] nums, int target) {
    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {
        int mid = left + (right - left) / 2; // Prevents overflow

        if (nums[mid] == target) return mid;

        // STEP 1: Identify which half is sorted
        if (nums[left] <= nums[mid]) { 
            // Left half [left...mid] is sorted
            
            // STEP 2: Check if target is in this sorted range
            if (nums[left] <= target && target < nums[mid]) {
                right = mid - 1; // It's in the left half
            } else {
                left = mid + 1;  // It's in the right (unsorted) half
            }
        } else {
            // Right half [mid...right] is sorted
            
            // STEP 2: Check if target is in this sorted range
            if (nums[mid] < target && target <= nums[right]) {
                left = mid + 1;  // It's in the right half
            } else {
                right = mid - 1; // It's in the left (unsorted) half
            }
        }
    }
    return -1;
}


}
