class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        for(int i=0;i<p.length();i++)
        {
            map1.put(p.charAt(i),map1.getOrDefault(p.charAt(i),0)+1);
        }
        int left = 0,k = p.length(),currentSize=0;
        for(int right=0;right<s.length();right++)
        {
            map2.put(s.charAt(right),map2.getOrDefault(s.charAt(right),0)+1);
            currentSize++;
            while(currentSize>k)
            {
                map2.put(s.charAt(left),map2.get(s.charAt(left))-1);
                if(map2.get(s.charAt(left)) == 0)
                {
                    map2.remove(s.charAt(left));
                }
                left++;
                currentSize--;
            }
            if(map1.equals(map2))
            {
                list.add(left);
            }
        }
        return list;
    }
}