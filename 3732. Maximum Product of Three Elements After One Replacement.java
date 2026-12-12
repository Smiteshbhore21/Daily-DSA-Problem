class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        int absMax1 = Integer.MIN_VALUE;
        int absMax2 = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int abs = Math.abs(nums[i]);
            if (abs > absMax1) {
                absMax2 = absMax1;
                absMax1 = abs;
            } else if (abs > absMax2) {
                absMax2 = abs;
            }
        }

        return (long) absMax1 * absMax2 * 100000;
    }
}
