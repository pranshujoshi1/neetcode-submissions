class Solution {
    public int trap(int[] height) {
        int leftMax = 0;
        int rightMax = 0;
        int left = 0;
        int right = height.length - 1;
        int trappedWater = 0;

        while(left < right){
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);

            if(leftMax <= rightMax){
                trappedWater += leftMax - height[left];
                left++;
            }else{
                trappedWater += rightMax - height[right];
                right--;
            }
        }
        return trappedWater;
    }
}
