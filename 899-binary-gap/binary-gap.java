class Solution {
    public int binaryGap(int n) {
        String bin = Integer.toBinaryString(n);
        int lastOne = -1;
        int maxDist = 0;

        for (int i = 0; i < bin.length(); i++) {
            if (bin.charAt(i) == '1') {
                if (lastOne != -1) {
                    maxDist = Math.max(maxDist, i - lastOne);
                }
                lastOne = i;
            }
        }

        return maxDist;
    }
}