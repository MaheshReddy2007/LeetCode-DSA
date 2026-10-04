class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int[] arr = new int[nums.length];
        Arrays.fill(arr,-1);
        for(int i=0;i<2*nums.length;i++)
        {
            int current = i%nums.length;
            while(!stack.isEmpty() && nums[stack.peek()]<nums[current])
            {
                arr[stack.pop()] = nums[current];
            }

            if(i<nums.length){
                stack.push(current);
            }
        }
        return arr;
    }
}