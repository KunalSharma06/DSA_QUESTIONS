
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += nums[i];
        }

        long left = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            left += nums[i];

            long leftAvg = left / (i + 1);

            long right = total - left;
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = right / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
