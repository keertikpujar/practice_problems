// Problem: 706. Intersection of two sorted arrays
// Link: https://takeuforward.org/practice/dsa/intersection-of-two-sorted-arrays?tab=peer-solutions

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;
class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int i,j,n;
        if(nums1.length>nums2.length){
             n=nums2.length;
        }
        else{
             n=nums1.length;
        }
        Set<Integer> set=new HashSet<>();
        for(i=0;i<nums1.length;i++){
            for(j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    set.add(nums2[j]);
                }
                
            }
        }
        int[] ans=new int[set.size()];
        int index=0;
        for (int num : set) {
            ans[index++] = num;
        }
         Arrays.sort(ans);
         return ans;

    }
}
