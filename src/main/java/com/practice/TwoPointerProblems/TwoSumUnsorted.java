package com.practice.TwoPointerProblems;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumUnsorted {

    public int[] twoSum(int[] nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
           int compliment = target - nums[i];
            if (map.containsKey(compliment)){
                return new int[]{map.get(compliment),i};
            }
            map.put(nums[i],i );


        }
        return new int[]{};
    }

    public static void main(String[] args) {
        TwoSumUnsorted obj = new TwoSumUnsorted();
        int [] arr = {3,2,4};
        System.out.println(Arrays.toString(obj.twoSum(arr, 6)));
    }
}
