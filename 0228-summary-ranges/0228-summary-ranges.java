class Solution {
    public List<String> summaryRanges(int[] nums) {

        List<String> result = new ArrayList<>();

        int n = nums.length;

        if (n == 0) {
            return result;
        }

        int start = 0;

        for (int i = 1; i < n; i++) {

            if ((long) nums[i] != (long) nums[i - 1] + 1) {

                if (start == i - 1) {
                    result.add(String.valueOf(nums[start]));
                } else {
                    result.add(nums[start] + "->" + nums[i - 1]);
                }

                start = i;
            }
        }

        // Handle the final range
        if (start == n - 1) {
            result.add(String.valueOf(nums[start]));
        } else {
            result.add(nums[start] + "->" + nums[n - 1]);
        }

        return result;
    }
}