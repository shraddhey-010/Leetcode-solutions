class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max_ones=0;
        int count=0;
        for(int i : nums)
        {
            if(i!=1)
            {
                max_ones=Math.max(count,max_ones);
                count=0;

            }
            else
            {
                count++;
            }
        }
        return Math.max(max_ones,count);

        
    }
}