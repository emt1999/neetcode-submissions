class Solution {
    public int maxArea(int[] heights) {
        int right = heights.length-1;
        int left = 0;
        int area = Math.min(heights[right],heights[left]) * (right - left);

        while(left<right){
            if(heights[right] > heights[left]){
                left++;
            }else{
                right--;
            }
            area = Math.max(area, Math.min(heights[right],heights[left]) * (right - left));
        }
        return area;
        
    }
}
