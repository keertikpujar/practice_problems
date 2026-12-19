// Problem: 296. Highest Occurring Element in an Array
// Link: https://takeuforward.org/practice/dsa/highest-occurring-element-in-an-array

class Solution {
    public int mostFrequentElement(int[] nums) {
        int[] hash = new int[10001];

        // Count the frequency of each element
        for (int num : nums) {
            hash[num]++;
        }

        int maxFreq = 0;
        int ans = -1;

        // Iterate in ascending order so ties automatically keep the smallest element
        for (int i = 1; i < hash.length; i++) {
            if (hash[i] > maxFreq) {
                maxFreq = hash[i];
                ans = i;
            }
        }

        return ans;
    }
}



