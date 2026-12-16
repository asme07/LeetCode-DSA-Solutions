class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        return (int) mergeSort(prefix, 0, n, lower, upper);
    }
    private long mergeSort(long[] sum, int left, int right,
                           int lower, int upper) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        long count = mergeSort(sum, left, mid, lower, upper)
                   + mergeSort(sum, mid + 1, right, lower, upper);
        int j = mid + 1;
        int k = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (j <= right && sum[j] - sum[i] < lower) {
                j++;
            }
            while (k <= right && sum[k] - sum[i] <= upper) {
                k++;
            }
            count += k - j;
        }
        long[] temp = new long[right - left + 1];
        int i = left;
        j = mid + 1;
        int index = 0;
        while (i <= mid && j <= right) {
            if (sum[i] <= sum[j]) {
                temp[index++] = sum[i++];
            } else {
                temp[index++] = sum[j++];
            }
        }
        while (i <= mid) {
            temp[index++] = sum[i++];
        }
        while (j <= right) {
            temp[index++] = sum[j++];
        }
        for (int x = 0; x < temp.length; x++) {
            sum[left + x] = temp[x];
        }
        return count;
    }
}