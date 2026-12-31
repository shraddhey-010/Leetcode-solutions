class Solution {
    public int captureForts(int[] forts) {
        int forts_captured = -1;
        int max_enemy_forts_captured = 0;

        for (int i = 0; i < forts.length; i++) {
            if (forts_captured != -1 && (forts[i] == 1 || forts[i] == -1)) {
                if (forts[i] != forts[forts_captured]) {
                    max_enemy_forts_captured = Math.max(max_enemy_forts_captured, i - forts_captured - 1);
                }
                forts_captured = i;
            } else if (forts_captured == -1 && (forts[i] == 1 || forts[i] == -1)) {
                forts_captured = i;
            }
        }

        return max_enemy_forts_captured;
    }
}