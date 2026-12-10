class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int m = nums.length;
        int n = operations.length;

        Map<Integer, Integer> numToIdx = new HashMap<>();

        for (int i = 0; i < m; i++) {
            numToIdx.put(nums[i], i);
        }

        int[] result = nums;
        for (int[] operation : operations) {
            int first = operation[0];
            int second = operation[1];

            int idx = numToIdx.get(first);

            result[idx] = second;

            numToIdx.remove(first);
            numToIdx.put(second, idx);
        }

        return result;
    }
}
