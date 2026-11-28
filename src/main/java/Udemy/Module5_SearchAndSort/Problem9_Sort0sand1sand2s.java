package Udemy.Module5_SearchAndSort;

import java.util.Arrays;

public class Problem9_Sort0sand1sand2s {

    public static void sort0sAnd1sAnd2s (int[] nums) {

        int left = -1;
        int right = nums.length;

        for (int i=0; i<right; i++) {
            if (nums[i]==0) {
                left++;
                int tmp = nums[i];
                nums[i] = nums[left];
                nums[left] = tmp;
            }
            else if (nums[i]==2) {
                right--;
                int tmp = nums[i];
                nums[i] = nums[right];
                nums[right] = tmp;
                i--;
            }
            else {
                continue;
            }
        }
    }

    public static void main (String[] args) {

        int[] nums;

        // [0, 0, 0, 0, 1, 1, 2, 2]
        nums = new int[] {0, 0, 1, 2, 0, 1, 2, 0};
        sort0sAnd1sAnd2s(nums);
        System.out.println(Arrays.toString(nums));
    }
}
