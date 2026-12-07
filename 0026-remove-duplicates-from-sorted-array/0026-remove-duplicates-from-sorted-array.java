class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length == 0)
        {
            return 0;
        }
        int count = 1,left = 0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=nums[left])
            {
                left++;
                nums[left] = nums[i];
                count++;
            }
        }
        return count;
    }
}