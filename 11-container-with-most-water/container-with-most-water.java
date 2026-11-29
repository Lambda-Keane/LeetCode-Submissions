class Solution {
    public int maxArea(int[] height) {
        int max = 0;
        int l = 0, r = height.length - 1;
        while (l < r) {
            int lowest = Math.min(height[l], height[r]);
            max = Math.max(max, Math.abs(l-r)*lowest);
            while (l < r && height[l] <= lowest) l++;
            while (l < r && height[r] <= lowest) r--; 
        }
        return max;
    }
}