class Solution {
    public int dominantIndex(int[] nums) {
        int maximum=nums[0];
        int maxIndex=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]>maximum)
            {
                maximum=nums[i];
                maxIndex=i;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            if(i!=maxIndex && maximum<2*nums[i])
            {
                return -1;
            }
        }
        return maxIndex;
       
    }
}