// Problem: 1024. Quick Sorting
// Link: https://takeuforward.org/practice/dsa/quick-sorting?tab=code

class Solution {
    public int[] quickSort(int[] nums) {
          qs(nums,0,nums.length-1);
           return nums;
    }
    static void qs(int[] nums,int low,int high){
        
        if(low<high){
            int pIndex=partion(nums,low,high);
            qs(nums,low,pIndex-1);
            qs(nums,pIndex+1,high);
        }
    }
    static int partion(int[] nums, int low, int high){
        int pivot=nums[low];
        int i=low;
        int j=high;
        while(i<j){
            while(nums[i]<=pivot && i<=high-1){
                i++;
            }
            while(pivot<nums[j] && j>=low+1){
                j--;
            }
            if(i<j) {
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
            }
        }
        int temp=nums[low];
        nums[low]=nums[j];
        nums[j]=temp;
        return j;
    }
}
