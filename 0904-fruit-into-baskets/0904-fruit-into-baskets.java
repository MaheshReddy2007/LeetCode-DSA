class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int maxLength = 0,left = 0,currentCount = 0;
        for(int right = 0;right<fruits.length;right++)
        {
            if(!map.containsKey(fruits[right]))
            {
                map.put(fruits[right],0);
                currentCount++;
            }
            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
            while(currentCount>2)
            {
                map.put(fruits[left],map.get(fruits[left])-1);
                if(map.get(fruits[left]) == 0)
                {
                    map.remove(fruits[left]);
                    currentCount--;
                }
                left++;
            }
            maxLength = Math.max(maxLength,right-left+1);
        }
        return maxLength;
    }
}