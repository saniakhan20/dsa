class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int minVal = Integer.MAX_VALUE, maxVal = Integer.MIN_VALUE;
        for (int num : nums) 
        {
            minVal = Math.min(minVal, num);
            maxVal = Math.max(maxVal, num);
        }
        if (minVal == maxVal) return 0;
        int bucketSize = (int) Math.ceil((double)(maxVal - minVal) / (n - 1)), bucketCount = (maxVal - minVal) / bucketSize + 1;

        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        
        Arrays.fill(bucketMin, Integer.MAX_VALUE);
        Arrays.fill(bucketMax, Integer.MIN_VALUE);
        for (int num : nums) 
        {
            int index = (num - minVal) / bucketSize;
            bucketMin[index] = Math.min(bucketMin[index], num);
            bucketMax[index] = Math.max(bucketMax[index], num);
        }
        int md = 0;
        int prevMax = minVal;
        for (int i = 0; i < bucketCount; i++) 
        {
            if (bucketMin[i] == Integer.MAX_VALUE) continue;
            md = Math.max(md, bucketMin[i] - prevMax);
            prevMax = bucketMax[i];
        }
        return md;
    }
}