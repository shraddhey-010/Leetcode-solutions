class Solution {
    public int maximumDifference(int[] nums) {
        int min=Integer.MAX_VALUE;int max_diff=-1;
         for(int n:nums)
         {
            if(n<=min)
            {
                min=n;
            }
            else
            {
                max_diff=Math.max(max_diff,n-min);
            }
         }
         return max_diff;
    }
}