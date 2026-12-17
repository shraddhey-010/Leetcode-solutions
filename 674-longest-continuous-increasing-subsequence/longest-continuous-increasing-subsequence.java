class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int subsequence_length=1;
        int current=nums[0];
        int maxlen=0;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>current)
            {
                subsequence_length++;
                current=nums[i];
            }
            else
            { 
                maxlen=Math.max(maxlen,subsequence_length);
                current=nums[i];
                subsequence_length=1;

            }
        }
      return  Math.max(maxlen,subsequence_length);  
    }
}