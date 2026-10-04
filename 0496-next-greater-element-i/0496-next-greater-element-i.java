class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < nums2.length; i++) {
            if (stack.isEmpty()) {
                stack.push(nums2[i]);
            } else {
                while (!stack.isEmpty() && stack.peek() < nums2[i]) {
                    map.put(stack.peek(), nums2[i]);
                    stack.pop();
                }
                stack.push(nums2[i]);
            }
        }
         while (!stack.isEmpty()) {
                map.put(stack.peek(), -1);
                stack.pop();
            }
        int[] arr = new int[nums1.length];
        for (int j = 0; j < nums1.length; j++) {
            arr[j] = map.get(nums1[j]);
        }
        return arr;
    }
}