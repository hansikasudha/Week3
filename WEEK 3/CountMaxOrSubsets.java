class CountMaxOrSubsets {
    public int countMaxOrSubsets(int[] nums) {
        int maxOr = 0;
        for (int num : nums) {
            maxOr |= num;
        }
        return dfs(nums, 0, 0, maxOr, false);
    }

    private int dfs(int[] nums, int idx, int currentOr, int maxOr, boolean nonEmpty) {
        if (idx == nums.length) {
            return (nonEmpty && currentOr == maxOr) ? 1 : 0;
        }

        // Include nums[idx]
        int include = dfs(nums, idx + 1, currentOr | nums[idx], maxOr, true);
        // Exclude nums[idx]
        int exclude = dfs(nums, idx + 1, currentOr, maxOr, nonEmpty);

        return include + exclude;
    }
}