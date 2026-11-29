class Solution {
    public int maxArea(int[] heights) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int lp  = 0;
        int rp = heights.length - 1;

        while(lp < rp){
            int h = Math.min(heights[lp], heights[rp]);
            int w = rp - lp;
            int area = h * w;
            max = Math.max(area, max);


            if(heights[lp] < heights[rp]){
                lp++;
            }else{
                rp--;
            }
        }
        return max;
    }
}
