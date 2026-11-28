package Udemy.Module5_SearchAndSort;

import java.util.Arrays;

public class Problem1_MergeSort {


    public static void mergeSort (int[] nums, int left, int right) {

        if (left<right) {
            int mid = (left+right)/2;
            mergeSort(nums, left, mid);
            mergeSort(nums, mid+1, right);
            merge(nums, left, mid, right);
        }
    }

    public static void merge (int[] nums, int left, int mid, int right) {
        int[] leftArray = new int[mid-left+1];
        int[] rightArray = new int[right-mid];

        int leftCounter = 0;
        for (int i=left; i<=mid; i++) {
            leftArray[leftCounter++] = nums[i];
        }

        int rightCounter = 0;
        for (int i=mid+1; i<=right; i++) {
            rightArray[rightCounter++] = nums[i];
        }


        leftCounter = 0;
        rightCounter = 0;
        int numsCounter = left;

        while (leftCounter<leftArray.length && rightCounter<rightArray.length) {
            if (leftArray[leftCounter]<=rightArray[rightCounter]) {
                nums[numsCounter] = leftArray[leftCounter];
                leftCounter++;
                numsCounter++;
            }
            else {
                nums[numsCounter] = rightArray[rightCounter];
                rightCounter++;
                numsCounter++;
            }
        }

        while (leftCounter<leftArray.length) {
            nums[numsCounter] = leftArray[leftCounter];
            leftCounter++;
            numsCounter++;
        }

        while (rightCounter<rightArray.length) {
            nums[numsCounter] = rightArray[rightCounter];
            rightCounter++;
            numsCounter++;
        }
    }

    public static void main (String[] args) {

        int[] nums;

        // [1, 2, 3, 4, 5, 6, 7, 8, 9]
        nums = new int[]{4, 7, 2, 8, 1, 3, 6, 9, 5};
        mergeSort(nums, 0, nums.length-1);
        System.out.println(Arrays.toString(nums));

        // [2, 3, 5, 6, 8, 10]
        nums = new int[]{10, 5, 3, 8, 2, 6};
        mergeSort(nums, 0, nums.length-1);
        System.out.println(Arrays.toString(nums));

        // [0, 0, 0, 0]
        nums = new int[]{0, 0, 0, 0};
        mergeSort(nums, 0, nums.length-1);
        System.out.println(Arrays.toString(nums));
    }
}
