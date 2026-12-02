class Solution {
    public int countQuadruplets(int[] nums) {
        int n = nums.length;
        int count = 0;
        // Offset by +100 since (nums[l] - nums[k]) can be as low as -99
        int[] freq = new int[301];

        for (int j = n - 3; j >= 1; j--) {
            int k = j + 1;
            // Record all (nums[l] - nums[k]) for l > k
            for (int l = k + 1; l < n; l++) {
                freq[nums[l] - nums[k] + 100]++;
            }

            // Count matching (nums[i] + nums[j]) for i < j
            for (int i = 0; i < j; i++) {
                count += freq[nums[i] + nums[j] + 100];
            }
        }

        return count;
    }
}
