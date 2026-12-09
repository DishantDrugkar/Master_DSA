package org.example.DSA.array.leetcode;

public class Leetcode_26_RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        int nums[] = {1};
        System.out.println(removeDuplicates(nums));
    }
    public static int removeDuplicates(int nums[]){
        int i=0;
        for(int j=1; j<nums.length; j++){
            if(nums[j] != nums[i]){
                nums[i+1] = nums[j];
                i++;
            }
        }
        return i+1;
    }
}
