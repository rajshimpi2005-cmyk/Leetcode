class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int Maxarea = 0;
        //Two Pointer
        while(left < right ){
            //Calculate Height[left] 
            int h = Math.min(height[left], height[right]);
            int weight = right - left;
            int Area = h * weight;
            Maxarea = Math.max(Maxarea, Area); 

            if(height[left] < height[right]){
                                        left++;
            }
            else{
                right--;
            }
        }
        return Maxarea;
    }
}