class Solution {
    public int maxArea(int[] height) {
        int max = 0;
        int l = 0, r = height.length - 1;
        while (l < r) {
            int lowest = Math.min(height[l], height[r]);
            int capacity = Math.abs(l-r)*lowest;
            max = Math.max(max, capacity);
            if (height[l] > height[r]) {
                r--;
            } else {
                l++;
            }
        }
        return max;
    }
}