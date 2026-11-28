package Udemy.Module5_SearchAndSort;

public class Problem2_InversionCount {

    public static int countInversions (int[] nums, int left, int right) {
        int count = 0;
        if (left<right) {
            int mid = (left+right)/2;
            count += countInversions(nums, left, mid);
            count += countInversions(nums, mid+1, right);
            count += merge(nums, left, mid, right);
        }
        return count;
    }

    public static int merge (int[] nums, int left, int mid, int right) {

        int[] leftArray = new int[mid-left+1];
        int[] rightArray = new int[right-mid];

        int leftCounter=0;
        for (int i=left; i<=mid; i++) {
            leftArray[leftCounter++] = nums[i];
        }

        int rightCounter = 0;
        for (int i=mid+1; i<=right; i++) {
            rightArray[rightCounter++] = nums[i];
        }

        int count = 0;
        leftCounter = 0;
        rightCounter = 0;

        while (leftCounter<leftArray.length) {
            if (rightCounter>=rightArray.length) {
                count += rightCounter;
                leftCounter++;
            }
            else if (leftArray[leftCounter]<=rightArray[rightCounter]) {
                leftCounter++;
            }
            else {
                while (rightCounter<rightArray.length &&
                        leftArray[leftCounter]>rightArray[rightCounter]) {
                    rightCounter++;
                }
                count += rightCounter;
                leftCounter++;
            }
        }


        leftCounter = 0;
        rightCounter = 0;
        int numsCounter = left;

        while (leftCounter<leftArray.length && rightCounter<rightArray.length) {
            if (leftArray[leftCounter]<=rightArray[rightCounter]) {
                nums[numsCounter++] = leftArray[leftCounter++];
            }
            else {
                nums[numsCounter++] = rightArray[rightCounter++];
            }
        }

        while (leftCounter<leftArray.length) {
            nums[numsCounter++] = leftArray[leftCounter++];
        }

        while (rightCounter<rightArray.length) {
            nums[numsCounter++] = rightArray[rightCounter++];
        }

        return count;
    }

    public static void main (String[] args) {

        // 5
        System.out.println(countInversions(new int[]{0, 5, 2, 3, 1}, 0, 4));

        // 3
        System.out.println(countInversions(new int[]{2, 4, 1, 3, 5}, 0, 4));

        // 0
        System.out.println(countInversions(new int[]{1, 2, 3, 4, 5}, 0, 4));
    }
}
