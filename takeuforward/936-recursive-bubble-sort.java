// Problem: 936. Recursive Bubble Sort
// Link: https://takeuforward.org/practice/dsa/recursive-bubble-sort

class Solution {
    public int[] bubbleSort(int[] nums) {
         RecursiveBubbleSort(nums,nums.length);
         return nums;
    }
    void RecursiveBubbleSort(int[] a,int n){
        if(n==1){
            return;
        }
        for(int i=0;i<n-1;i++){
            if(a[i]>a[i+1]){
                int temp=a[i];
                a[i]=a[i+1];
                a[i+1]=temp;
            }
            
        }RecursiveBubbleSort(a,n-1);
    }
}
