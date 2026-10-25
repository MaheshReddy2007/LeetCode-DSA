class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxAverage = Integer.MIN_VALUE;
        int currentSum = 0;
        int left =0;
        for(int i=0;i<nums.length;i++)
        {
            currentSum+=nums[i];
            if(i>=k-1)
            {
                maxAverage = Math.max(maxAverage,(double)currentSum/k);
                currentSum-=nums[left];
                left++;
            }
        }
        return maxAverage;
    }
}