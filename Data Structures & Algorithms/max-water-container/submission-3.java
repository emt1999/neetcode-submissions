class Solution {
    public int maxArea(int[] heights) {
        int left =0;
        int right = heights.length-1;
        int maxArea = 0; //right-left * min(left,right)
        
        while(left<right){
            int area = (right-left) * Math.min(heights[left],heights[right]);
            if(area>maxArea){
                maxArea = area;
            }
            if(heights[left]<heights[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
}
