class Solution {

    public boolean canJump(int[] nums) {

        // Farthest index we can reach
        int farthest = 0;

        for (int i = 0; i < nums.length; i++) {

            // Current index is unreachable
            if (i > farthest) {
                return false;
            }

            // Update farthest reachable index
            farthest = Math.max(
                farthest,
                i + nums[i]
            );

            // Destination is reachable
            if (farthest >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }
}