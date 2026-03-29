class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] nums = numbers;
        int n = numbers.length;
        int l=0, r=n-1;

        while(l<r) {
            int curSum = nums[l]+nums[r];  
            if(curSum == target) {
                int[] res = {l+1, r+1};
                return res;
            }
            if(curSum < target)
                l++;
            else
                r--;
            
        }
        return new int[2];
    }
}
