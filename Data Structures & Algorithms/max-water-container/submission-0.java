class Solution {
    public int maxArea(int[] heights) {
        int maxArea=0;
        int left=0;
        int right=heights.length-1;
            while(left<right){
                int width=right-left;
                int minHeight=Math.min(heights[left],heights[right]);
                maxArea=Math.max(maxArea,minHeight*width);
            if(heights[right]>heights[left]){
                left++;
            }
            else{
                right--;
            }
            }
            
         return maxArea;
    }
}
