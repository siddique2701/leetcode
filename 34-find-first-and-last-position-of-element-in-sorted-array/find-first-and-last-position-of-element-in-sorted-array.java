
class Solution {

    public int[] searchRange(int[] nums, int target) {

        int[] result = {-1, -1};

        // Step 1: Find Lower Bound
        int low = 0;
        int high = nums.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] >= target) {

                high = mid;
            }
            else {

                low = mid + 1;
            }
        }

        int first = low;

        // Target does not exist
        if (first == nums.length || nums[first] != target) {

            return result;
        }

        // Step 2: Find Upper Bound
        low = 0;
        high = nums.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] > target) {

                high = mid;
            }
            else {

                low = mid + 1;
            }
        }

        int last = low - 1;

        result[0] = first;
        result[1] = last;

        return result;
    }
}
