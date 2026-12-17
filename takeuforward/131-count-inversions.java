// Problem: 131. Count Inversions
// Link: https://takeuforward.org/practice/dsa/count-inversions

class Solution {
    public long numberOfInversions(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        return mergeSort(nums, temp, 0, n - 1);
    }

    private long mergeSort(int[] nums, int[] temp, int low, int high) {
        long count = 0;
        if (low >= high) {
            return count;
        }
        int mid = low + (high - low) / 2;
        count += mergeSort(nums, temp, low, mid);        // Left half
        count += mergeSort(nums, temp, mid + 1, high);   // Right half
        count += merge(nums, temp, low, mid, high);      // Count & merge
        return count;
    }

    private long merge(int[] nums, int[] temp, int low, int mid, int high) {
        int left = low;
        int right = mid + 1;
        int idx = low;
        long count = 0;

        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
                temp[idx++] = nums[left++];
            } else {
                // Since the left half is sorted, all remaining elements
                // from 'left' to 'mid' are greater than nums[right].
                count += (mid - left + 1);
                temp[idx++] = nums[right++];
            }
        }

        while (left <= mid) {
            temp[idx++] = nums[left++];
        }
        while (right <= high) {
            temp[idx++] = nums[right++];
        }

        for (int i = low; i <= high; i++) {
            nums[i] = temp[i];
        }

        return count;
    }
}
