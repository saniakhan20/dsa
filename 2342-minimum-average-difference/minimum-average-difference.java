
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, left = 0, ma = Long.MAX_VALUE;
        int mi = 0, n = nums.length;
        for (int x : nums)
            total += x;
        for (int i = 0; i < n; i++) 
        {
            left += nums[i];
            long a1 = left / (i + 1), a2 = (i == n - 1) ? 0 : (total - left) / (n - i - 1);
            long m = Math.abs(a1 - a2);
            if (m < ma) 
            {
                ma = m;
                mi = i;
            }
        }
        return mi;
    }
}
