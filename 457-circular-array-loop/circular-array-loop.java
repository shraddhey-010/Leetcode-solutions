class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                continue;
            }

            int slow = i;
            int fast = i;
            boolean isForward = nums[i] > 0;

            while (true) {
                slow = getNext(nums, isForward, slow);
                if (slow == -1) {
                    break;
                }

                fast = getNext(nums, isForward, fast);
                if (fast == -1) {
                    break;
                }

                fast = getNext(nums, isForward, fast);
                if (fast == -1) {
                    break;
                }

                if (slow == fast) {
                    return true;
                }
            }

            int curr = i;
            while (nums[curr] != 0 && (nums[curr] > 0) == isForward) {
                int next = ((curr + nums[curr]) % n + n) % n;
                nums[curr] = 0;
                curr = next;
            }
        }

        return false;
    }

    private int getNext(int[] nums, boolean isForward, int current) {
        int n = nums.length;
        boolean direction = nums[current] > 0;

        if (direction != isForward) {
            return -1;
        }

        int next = ((current + nums[current]) % n + n) % n;

        if (next == current) {
            return -1;
        }

        return next;
    }
}