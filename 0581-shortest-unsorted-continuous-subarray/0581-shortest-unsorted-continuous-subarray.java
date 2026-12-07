class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] arr = nums.clone();
        Arrays.sort(nums);
        int left = 0,right = nums.length-1;
        while(left<nums.length && arr[left] == nums[left]) left++;
        if(left == nums.length) return 0;
        while(right>=0 && arr[right] == nums[right]) right--;
        return right - left + 1;
    }
}