// Problem: 793. Recursive Insertion Sort
// Link: https://takeuforward.org/practice/dsa/recursive-insertion-sort?tab=problem

class Solution {
    public int[] insertionSort(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }
        sortRecursive(nums, 1);
        return nums;
    }

    private void sortRecursive(int[] nums, int index) {
        if (index == nums.length) {
            return;
        }

        int key = nums[index];
        int pos = insert(nums, index - 1, key);
        nums[pos + 1] = key;

        sortRecursive(nums, index + 1);
    }

    private int insert(int[] nums, int j, int key) {
        if (j < 0 || nums[j] <= key) {
            return j;
        }
        nums[j + 1] = nums[j];
        return insert(nums, j - 1, key);
    }
}
