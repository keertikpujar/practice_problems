// Problem: 138. Find the repeating and missing number
// Link: https://takeuforward.org/practice/dsa/find-the-repeating-and-missing-number?tab=code

class Solution {
    public int[] findMissingRepeatingNumbers(int[] nums) {
        long n = nums.length;

        // Expected sum and sum of squares for [1, n]
        long expectedSum = (n * (n + 1)) / 2;
        long expectedSqSum = (n * (n + 1) * (2 * n + 1)) / 6;

        long actualSum = 0;
        long actualSqSum = 0;

        for (int num : nums) {
            actualSum += num;
            actualSqSum += (long) num * num;
        }

        // val1 = A - B
        long val1 = actualSum - expectedSum;
        // val2 = A^2 - B^2
        long val2 = actualSqSum - expectedSqSum;

        // val2 / val1 = A + B
        long sumAB = val2 / val1;

        long repeating = (val1 + sumAB) / 2;
        long missing = repeating - val1;

        return new int[]{(int) repeating, (int) missing};
    }
}
