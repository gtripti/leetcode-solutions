// Last updated: 12/28/2026, 5:37:50 PM
class Solution {
    public int maxArea(int[] height) {
        int left =0;
        int right = height.length -1;
        int maxArea = 0;

        while(left<right){
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int area = width * minHeight;
            maxArea = Math.max(maxArea, area);

            if(height[left] < height[right]){ // moving the wall which is shorter thinking if we find a taller height then it can store more water.
                left++;
            } else{
                right --;
            }
        }

        return maxArea;
        
    }
}