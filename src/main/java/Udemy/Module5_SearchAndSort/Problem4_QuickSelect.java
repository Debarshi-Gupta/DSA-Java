package Udemy.Module5_SearchAndSort;

public class Problem4_QuickSelect {

    public static int quickSelect (int[] nums, int left, int right, int k) {
        if (left<right) {
            int pivot = partition(nums, left, right);
            if (pivot==(k-1)) {
                return nums[pivot];
            }
            else if (pivot<(k-1)) {
                return quickSelect(nums, pivot+1, right, k);
            }
            else {
                return quickSelect(nums, left, pivot-1, k);
            }
        }
        else {
            return nums[left];
        }
    }

    public static int partition (int[] nums, int left, int right) {

        int pivot = right;

        int idx = left;

        for (int i=left; i<=right-1; i++) {
            if (nums[i]<nums[pivot]) {
                int tmp = nums[idx];
                nums[idx] = nums[i];
                nums[i] = tmp;
                idx++;
            }
        }

        int tmp = nums[idx];
        nums[idx] = nums[pivot];
        nums[pivot] = tmp;

        return idx;
    }

    public static void main (String[] args) {

        // 2
        System.out.println(quickSelect(
                new int[]{3, 5, 2, 1, 4}, 0, 4, 2
        ));

        // 5
        System.out.println(quickSelect(
                new int[]{5, 5, 2, 1, 5}, 0, 4, 4
        ));

        // 9
        System.out.println(quickSelect(
                new int[]{9}, 0, 0, 1
        ));
    }
}
