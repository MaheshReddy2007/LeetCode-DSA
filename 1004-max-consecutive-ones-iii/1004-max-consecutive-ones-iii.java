class Solution {
    public int longestOnes(int[] nums, int k) {
        int max = 0, currentK = 0,left = 0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i] == 0) currentK++;
            while(currentK > k)
            {
                if(nums[left] == 0)
                {
                    currentK--;
                }
                left++;
            }
            max = Math.max(max,i-left+1);
        }
        return max;
    }
}