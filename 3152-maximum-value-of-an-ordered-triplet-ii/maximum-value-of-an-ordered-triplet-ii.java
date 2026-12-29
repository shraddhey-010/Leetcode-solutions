class Solution {
    public long maximumTripletValue(int[] nums) {
        long ans = 0;
        long maxDiff = 0;
        long maxPrefix = 0;

        for (int num : nums) {
            ans = Math.max(ans, maxDiff * num);
            maxDiff = Math.max(maxDiff, maxPrefix - num);
            maxPrefix = Math.max(maxPrefix, num);
        }

        return ans;
    }
}