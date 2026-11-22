class Solution {
    public String minWindow(String s, String t) {
        if (t.isEmpty() || s.isEmpty()) {
            return "";
        }
        HashMap<Character, Integer> tMap = new HashMap<>();
        HashMap<Character, Integer> sMap = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            tMap.put(t.charAt(i), tMap.getOrDefault(t.charAt(i), 0) + 1);
        }
        String result = "";
        int left = 0, tracker = t.length();
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (tMap.containsKey(ch) && tMap.get(ch) > sMap.getOrDefault(ch, 0)) {
                tracker--;
            }
            sMap.put(ch, sMap.getOrDefault(ch, 0) + 1);
            while (tracker == 0) {
                if (result.isEmpty() || right - left + 1 < result.length()) {
                    result = s.substring(left, right + 1);
                }
                char leftChar = s.charAt(left);

                sMap.put(leftChar, sMap.get(leftChar) - 1);

                if (tMap.containsKey(leftChar) && tMap.get(leftChar) > sMap.get(leftChar)) {
                    tracker++;
                }

                left++;
            }
        }
        return result;
    }
}