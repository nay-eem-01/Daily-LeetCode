package com.practice;

import java.util.HashSet;

public class Solution {

    public int minSubArrayLen(int target, int[] nums) {
        int left=0,right=0,sum=0;
        int minLength=Integer.MAX_VALUE;

        if (nums.length == 0){
            return 0;
        }
        while (right<nums.length){
            sum = sum+nums[right];
            while (sum>=target){
                minLength = Math.min(minLength,right-left+1);
                sum = sum-nums[left];
                left++;
            }
            right++;
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int [] nums = {1,4,4};
        System.out.println(s.minSubArrayLen(4,nums));
    }

}