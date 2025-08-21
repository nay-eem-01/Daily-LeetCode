package com.practice.TwoPointerProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        int left, right, target, currentSum;

        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            left = i + 1;
            right = nums.length - 1;
            target = -nums[i];

            while (left < right) {
                currentSum = nums[left] + nums[right];
                if (currentSum == target) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    left++;
                    right--;

                } else if (currentSum > target) {
                    right--;
                } else {
                    left++;
                }

            }


        }
        return result;

    }

    public static void main(String[] args) {
        ThreeSum threeSum = new ThreeSum();
        int[] arr = {-1, 0, 1, 2, -1, -4};
        System.out.println(threeSum.threeSum(arr));
    }
}
