class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) continue;
            boolean forward = nums[i] > 0;
            int slow = i;
            int fast = i;
            while (true) {
                slow = next(nums, slow, forward);
                if (slow == -1) break;
                fast = next(nums, fast, forward);
                if (fast == -1) break;
                fast = next(nums, fast, forward);
                if (fast == -1) break;
                if (slow == fast) {
                    return true;
                }
            }
            int curr = i;
            while (nums[curr] != 0 && (nums[curr] > 0) == forward) {
                int next = getNext(nums, curr);
                nums[curr] = 0;
                curr = next;
            }
        }
        return false;
    }
    private int next(int[] nums, int i, boolean forward) {
        if ((nums[i] > 0) != forward) {
            return -1;
        }
        int j = getNext(nums, i);
        if (j == i) {
            return -1;
        }
        return j;
    }
    private int getNext(int[] nums, int i) {
        int n = nums.length;
        return ((i + nums[i]) % n + n) % n;
    }
}