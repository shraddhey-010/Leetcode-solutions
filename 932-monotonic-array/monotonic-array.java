class Solution {
    public boolean isMonotonic(int[] nums) {
         boolean monotonic_inc=true; boolean monotonic_dec=true;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i-1]<nums[i])
            {
                monotonic_dec=false;
            }
            if(nums[i-1]>nums[i])
            {
                monotonic_inc=false;
            }

            if(!monotonic_inc && !monotonic_dec)
            {
                return false;
            }

        }
        return true;

         
    }
}