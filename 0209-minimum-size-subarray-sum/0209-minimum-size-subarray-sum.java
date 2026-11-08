class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE,left = 0,currentSum=0;
        for(int right = 0;right<nums.length;right++)
        {
            currentSum+=nums[right];
            while(currentSum>=target)
            {
                minLength = Math.min(minLength,right-left+1);
                currentSum-=nums[left];
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? 0:minLength;
    }
}