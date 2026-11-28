package Udemy.Module5_SearchAndSort;

import java.util.Arrays;

public class Problem3_QuickSort {

    public static void quickSort (int[] nums, int left, int right) {

        if (left<right) {
            int pivot = partition(nums, left, right);
            quickSort(nums, left, pivot-1);
            quickSort(nums, pivot+1, right);
        }
    }

    public static int partition (int[] nums, int left, int right) {

        int pivot = right;

        int idx = left;

        for (int i=left; i<right; i++) {
            if (nums[i]<nums[pivot]) {
                int tmp = nums[i];
                nums[i] = nums[idx];
                nums[idx] = tmp;
                idx++;
            }
        }

        int tmp = nums[pivot];
        nums[pivot] = nums[idx];
        nums[idx] = tmp;

        return idx;
    }

    public static void main (String[] args) {

        int[] nums;

        // [1, 2, 3, 4, 5, 6, 7, 8, 9]
        nums = new int[]{4, 7, 2, 8, 1, 3, 6, 9, 5};
        quickSort(nums, 0, nums.length-1);
        System.out.println(Arrays.toString(nums));

        // [2, 3, 5, 6, 8, 10]
        nums = new int[]{10, 5, 3, 8, 2, 6};
        quickSort(nums, 0, nums.length-1);
        System.out.println(Arrays.toString(nums));

        // [0, 0, 0, 0]
        nums = new int[]{0, 0, 0, 0};
        quickSort(nums, 0, nums.length-1);
        System.out.println(Arrays.toString(nums));
    }
}
