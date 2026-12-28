class Solution {
    public int maximumDifference(int[] nums) {
        int min_so_far=nums[0];
        int max_diffrence=-1;
        for(int i=1;i<nums.length;i++)
        {   
            if(nums[i]>min_so_far){
            
              max_diffrence=Math.max(max_diffrence,nums[i]-min_so_far);
            }
            
            min_so_far=Math.min(min_so_far,nums[i]);
        }
         
       return max_diffrence;
        
    }
}