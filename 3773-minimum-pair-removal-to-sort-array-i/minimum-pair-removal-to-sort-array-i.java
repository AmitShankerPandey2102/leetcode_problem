
class Solution {
    public int minimumPairRemoval(int[] nums) {

        int n = nums.length;
        int count = 0;

        while (true) {

            // Step 1: Check if array is sorted
            boolean sorted = true;

            for (int i = 0; i < n - 1; i++) {
                if (nums[i] > nums[i + 1]) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) {
                return count;
            }

            // Step 2: Find minimum adjacent pair
            int left = 0;
            int right = 1;

            int minSum = Integer.MAX_VALUE;
            int index = 0;

            while (right < n) {

                int sum = nums[left] + nums[right];

                if (sum < minSum) {
                    minSum = sum;
                    index = left;
                }

                left++;
                right++;
            }

            // Step 3: Replace pair with their sum
            nums[index] = minSum;

            // Step 4: Shift remaining elements left
            for (int i = index + 1; i < n - 1; i++) {
                nums[i] = nums[i + 1];
            }

            n--;
            count++;
        }
    }
}
