class Solution {
    public int[] findIndices(int[] nums, int indexDifference, int valueDifference) {
        int minidx = 0;
        int maxidx = 0;
        for(int j =indexDifference;j<nums.length;j++)
        {  int i=j-indexDifference;
            if(nums[i]>nums[maxidx])
            {
                maxidx=i;
            }
            if(nums[i]<nums[minidx])
            {
                minidx=i;
            }
            if(Math.abs(nums[j]-nums[maxidx])>=valueDifference)
            {
                return new int[]{maxidx,j};
            }
            if(Math.abs(nums[j]-nums[minidx])>=valueDifference)
            {
                return new int[]{minidx,j};
            }

        } 
        return new int[]{-1,-1};
        
    }
}