class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int currVal = target - nums[i];

            if (map.containsKey(currVal) && map.get(currVal) != i) {
                return new int[] {i, map.get(currVal)};
            }
        }

        return new int[0];
    }
}
