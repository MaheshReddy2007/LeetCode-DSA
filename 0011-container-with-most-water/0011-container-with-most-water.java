class Solution {
    public int maxArea(int[] height) {
        int start = 0,end =height.length-1,maxArea =0;
        while(start<end)
        {
            int length = Math.min(height[start],height[end]);
            int breadth = end-start;
            int currentArea = length*breadth;
            if(maxArea<currentArea)
            {
                maxArea = currentArea;
            }
            if(height[start]<height[end])
            {
                start++;
            }
            else
            {
                end--;
            }
        }
        return maxArea;
    }
}