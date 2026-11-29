class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[nums[0]];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }

        int entry = 0;
        while (entry != slow) {
            entry = nums[entry];
            slow = nums[slow];
        }

        return entry;
    }
}