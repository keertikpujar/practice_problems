// Problem: 1020. Merge Sorting
// Link: https://takeuforward.org/practice/dsa/merge-sorting?tab=code

class Solution {
    public int[] mergeSort(int[] nums) {
        MS(nums,0,nums.length-1);
        return nums;
    }
    void MS(int [] a, int low, int high){
        if(low>=high) return;
        int mid=(low+high)/2;
        MS(a,low,mid);
        MS(a,mid+1,high);
        Merge(a,low,mid,high);
    }
    int[] Merge (int[] arr,int low,int mid,int high){
        int[] temp=new int[high-low+1];
        int i=0;
        int left=low;
        int right=mid+1;
        while(left<=mid && right<=high){
            if(arr[left]<=arr[right]){
                temp[i++]=arr[left++];
            }
            else{
                temp[i++]=arr[right++];
            }
        }
        while(left<=mid){
            temp[i++]=arr[left++];
        }
        while(right<=high){
            temp[i++]=arr[right++];
        }
        for(int j=low;j<=high;j++){
            arr[j]=temp[j-low];
        }
        return arr;
        
        
    }
}
