class Solution {  //running state sum
    public int maxAscendingSum(int[] nums) {
        int sum=nums[0];
        int max_sum=0;
        int current =nums[0];
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>current)
            {
                sum=sum+nums[i];
                current=nums[i];
            }
            else
            {
                max_sum=Math.max(max_sum,sum);
                current=nums[i];
                sum=nums[i];
            }
        }
        return Math.max(sum,max_sum);
        
    }
}