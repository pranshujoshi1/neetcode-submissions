class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        HashSet<Integer> set = new HashSet<>();
        int maxCount = 1;

        for (int val : nums) {
            set.add(val);
        }

        for (int ans : set) {
            if (!set.contains(ans - 1)) {
                int count = 1;
                int currNum = ans;

                while (set.contains(currNum + 1)) {
                    currNum++;
                    count++;
                }
                maxCount = Math.max(maxCount, count);
            }
        }

        return maxCount;
    }
}
