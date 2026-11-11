class Solution {
    public String minWindow(String s, String t) {
        if (t.length() == 0 || s.length() < t.length())
            return "";

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);

            while (isValid(map1, map2)) {

                int currentLength = right - left + 1;

                if (currentLength < minLength) {
                    minLength = currentLength;
                    start = left;
                }

                char removed = s.charAt(left);

                map2.put(removed, map2.get(removed) - 1);

                if (map2.get(removed) == 0) {
                    map2.remove(removed);
                }

                left++;
            }
        }

        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLength);
    }

    private boolean isValid(
            HashMap<Character, Integer> map1,
            HashMap<Character, Integer> map2) {

        for (char ch : map1.keySet()) {

            if (map2.getOrDefault(ch, 0) < map1.get(ch)) {
                return false;
            }
        }

        return true;
    }
}
