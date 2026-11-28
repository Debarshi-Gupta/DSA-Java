
Loading older messages…
Continued from
DSA Code Analysis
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
            if (leftArray[leftCounter]<=rightArray[rightCounter]) {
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

        System.out.println(countInversions(new int[]{0, 5, 2, 3, 1}, 0, 4));
    }
}\

…
# Inversion Count

**Difficulty:** Hard

## Problem Statement

Given an integer array `nums` and two indices `left` and `right`, count the number of **inversions** in the specified subarray.

An inversion is a pair of indices `(i, j)` satisfying both conditions:

- \(left \leq i < j \leq right\)
- `nums[i] > nums[j]`

Return the total number of inversions in the specified range.

Use the **Merge Sort** algorithm to count inversions efficiently while merging the two sorted halves.

**Note:** The implementation also sorts the specified range of the original array in ascending order as a side effect.

## Expected Time Complexity

- **Time:** \(O(n \log n)\), where \(n\) is the number of elements in the specified range.
- **Space:** \(O(n)\) auxiliary space for the temporary arrays used during merging, plus \(O(\log n)\) recursion stack space.

## Function Signatures

```java
public static int countInversions(int[] nums, int left, int right)

public static int merge(int[] nums, int left, int mid, int right)
```

## Parameters

- `nums`: The integer array in which inversions must be counted.
- `left`: The starting index of the range, inclusive.
- `right`: The ending index of the range, inclusive.
- `mid`: The midpoint separating the two sorted halves; used by the `merge` helper method.

## Return Value

An integer representing the total number of inversions in the specified range.

The original array is also modified: the elements between `left` and `right` are sorted in ascending order.

## Examples

### Example 1

**Input**
```text
nums = [0, 5, 2, 3, 1]
left = 0
right = 4
```

**Output**
```text
5
```

**Explanation:** The following five pairs are inversions:

- `(5, 2)`
- `(5, 3)`
- `(5, 1)`
- `(2, 1)`
- `(3, 1)`

The array is sorted as a side effect:

```text
[0, 1, 2, 3, 5]
```

### Example 2

**Input**
```text
nums = [2, 4, 1, 3, 5]
left = 0
right = 4
```

**Output**
```text
3
```

**Explanation:** The inversions are `(2, 1)`, `(4, 1)`, and `(4, 3)`.

### Example 3

**Input**
```text
nums = [1, 2, 3, 4, 5]
left = 0
right = 4
```

**Output**
```text
0
```

**Explanation:** The array is already sorted in ascending order, so no inversions exist.

### Example 4

**Input**
```text
nums = [5, 4, 3, 2, 1]
left = 0
right = 4
```

**Output**
```text
10
```

**Explanation:** Every pair of elements forms an inversion because the array is sorted in descending order. The total number of inversions is \(5 \times 4 / 2 = 10\).

### Example 5

**Input**
```text
nums = [10, 5, 3, 8, 2, 6]
left = 1
right = 4
```

**Output**
```text
5
```

**Explanation:** The specified subarray is `[5, 3, 8, 2]`. Its inversions are `(5, 3)`, `(5, 2)`, `(3, 2)`, `(8, 2)`, and `(8, 6)` is outside the specified range, so it is not counted. The actual inversion count is **4**.

## Constraints

- \(1 \leq \text{nums.length} \leq 10^5\)
- \(-10^9 \leq \text{nums}[i] \leq 10^9\)
- \(0 \leq left \leq right < \text{nums.length}\)
- Only pairs entirely within the specified range are considered.
- Equal elements do not form inversions.
- The total inversion count must fit within the Java `int` range.

## Implementation Note

The provided implementation has a potential `ArrayIndexOutOfBoundsException` in the inversion-counting loop. It accesses `rightArray[rightCounter]` before checking whether `rightCounter` has reached the end of the array.

The comparison should guard against this condition:

```java
rightCounter < rightArray.length
```

Also, the inversion count must be based on the number of elements in the right half that are smaller than the current element in the left half.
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

        System.out.println(countInversions(new int[]{0, 5, 2, 3, 1}, 0, 4));
    }
}\

…
# Inversion Count

**Difficulty:** Hard

## Problem Statement

Given an integer array `nums` and two indices `left` and `right`, count the total number of **inversions** in the specified subarray.

An inversion is a pair of indices `(i, j)` satisfying both conditions:

- \(left \leq i < j \leq right\)
- `nums[i] > nums[j]`

Return the total number of inversions in the specified range.

Use the **Merge Sort** algorithm to count inversions efficiently while merging the two sorted halves.

**Note:** The implementation also sorts the specified range of the original array in ascending order as a side effect.

## Expected Time Complexity

- **Time:** \(O(n \log n)\), where \(n\) is the number of elements in the specified range.
- **Space:** \(O(n)\) auxiliary space for temporary arrays, plus \(O(\log n)\) recursion stack space.

## Function Signatures

```java
public static int countInversions(int[] nums, int left, int right)

public static int merge(int[] nums, int left, int mid, int right)
```

## Parameters

- `nums`: The integer array in which inversions must be counted.
- `left`: The starting index of the range, inclusive.
- `right`: The ending index of the range, inclusive.
- `mid`: The midpoint separating the two sorted halves; used by the `merge` helper method.

## Return Value

An integer representing the total number of inversions in the specified range.

The original array is also modified: the elements between `left` and `right` are sorted in ascending order.

## Examples

### Example 1

**Input**
```text
nums = [0, 5, 2, 3, 1]
left = 0
right = 4
```

**Output**
```text
5
```

**Explanation:** The following five pairs are inversions:

- `(5, 2)`
- `(5, 3)`
- `(5, 1)`
- `(2, 1)`
- `(3, 1)`

The array is sorted as a side effect:

```text
[0, 1, 2, 3, 5]
```

### Example 2

**Input**
```text
nums = [2, 4, 1, 3, 5]
left = 0
right = 4
```

**Output**
```text
3
```

**Explanation:** The inversions are `(2, 1)`, `(4, 1)`, and `(4, 3)`.

### Example 3

**Input**
```text
nums = [1, 2, 3, 4, 5]
left = 0
right = 4
```

**Output**
```text
0
```

**Explanation:** The array is already sorted in ascending order, so no inversions exist.

### Example 4

**Input**
```text
nums = [5, 4, 3, 2, 1]
left = 0
right = 4
```

**Output**
```text
10
```

**Explanation:** Every pair of elements forms an inversion because the array is sorted in descending order. The total number of inversions is \(5 \times 4 / 2 = 10\).

### Example 5

**Input**
```text
nums = [10, 5, 3, 8, 2, 6]
left = 1
right = 4
```

**Output**
```text
4
```

**Explanation:** Only the subarray `[5, 3, 8, 2]` is considered. Its inversions are `(5, 3)`, `(5, 2)`, `(3, 2)`, and `(8, 2)`. Elements outside the specified range are ignored.

## Constraints

- \(1 \leq \text{nums.length} \leq 10^5\)
- \(-10^9 \leq \text{nums}[i] \leq 10^9\)
- \(0 \leq left \leq right < \text{nums.length}\)
- Only pairs entirely within the specified range are considered.
- Equal elements do not form inversions.
- The total inversion count must fit within the Java `int` range.

## Implementation Note

The updated implementation handles the case where `rightCounter` reaches the end of `rightArray`, but it contains a potential infinite loop:

```java
if (rightCounter >= rightArray.length) {
    count += rightCounter;
}
```

The `leftCounter` must also be incremented in this branch. Otherwise, the outer loop repeatedly processes the same left element.

Also, for large arrays, the maximum inversion count can exceed the Java `int` range. Consider using `long` for the inversion count and the return type if supporting arrays of up to \(10^5\) elements.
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

        System.out.println(countInversions(new int[]{0, 5, 2, 3, 1}, 0, 4));
    }
}\

…
# Inversion Count

**Difficulty:** Hard

## Problem Statement

Given an integer array `nums` and two indices `left` and `right`, count the total number of **inversions** in the specified subarray.

An inversion is a pair of indices `(i, j)` satisfying both conditions:

- \(left \leq i < j \leq right\)
- `nums[i] > nums[j]`

Return the total number of inversions in the specified range.

Use the **Merge Sort** algorithm to count inversions efficiently while merging the two sorted halves.

**Note:** The implementation also sorts the specified range of the original array in ascending order as a side effect.

## Expected Time Complexity

- **Time:** \(O(n \log n)\), where \(n\) is the number of elements in the specified range.
- **Space:** \(O(n)\) auxiliary space for temporary arrays, plus \(O(\log n)\) recursion stack space.

## Function Signatures

```java
public static int countInversions(int[] nums, int left, int right)

public static int merge(int[] nums, int left, int mid, int right)
```

## Parameters

- `nums`: The integer array in which inversions must be counted.
- `left`: The starting index of the range, inclusive.
- `right`: The ending index of the range, inclusive.
- `mid`: The midpoint separating the two sorted halves; used by the `merge` helper method.

## Return Value

An integer representing the total number of inversions in the specified range.

The original array is also modified: the elements between `left` and `right` are sorted in ascending order.

## Examples

### Example 1

**Input**
```text
nums = [0, 5, 2, 3, 1]
left = 0
right = 4
```

**Output**
```text
5
```

**Explanation:** The following five pairs are inversions:

- `(5, 2)`
- `(5, 3)`
- `(5, 1)`
- `(2, 1)`
- `(3, 1)`

The array is sorted as a side effect:

```text
[0, 1, 2, 3, 5]
```

### Example 2

**Input**
```text
nums = [2, 4, 1, 3, 5]
left = 0
right = 4
```

**Output**
```text
3
```

**Explanation:** The inversions are `(2, 1)`, `(4, 1)`, and `(4, 3)`.

### Example 3

**Input**
```text
nums = [1, 2, 3, 4, 5]
left = 0
right = 4
```

**Output**
```text
0
```

**Explanation:** The array is already sorted in ascending order, so no inversions exist.

### Example 4

**Input**
```text
nums = [5, 4, 3, 2, 1]
left = 0
right = 4
```

**Output**
```text
10
```

**Explanation:** Every pair of elements forms an inversion because the array is sorted in descending order. The total number of inversions is \(5 \times 4 / 2 = 10\).

### Example 5

**Input**
```text
nums = [10, 5, 3, 8, 2, 6]
left = 1
right = 4
```

**Output**
```text
4
```

**Explanation:** Only the subarray `[5, 3, 8, 2]` is considered. Its inversions are `(5, 3)`, `(5, 2)`, `(3, 2)`, and `(8, 2)`. Elements outside the specified range are ignored.

## Constraints

- \(1 \leq \text{nums.length} \leq 10^5\)
- `nums[i]` is a valid Java `int`.
- \(0 \leq left \leq right < \text{nums.length}\)
- Only pairs entirely within the specified range are considered.
- Equal elements do not form inversions.
- The total inversion count must fit within the Java `int` range.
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
}\

…
# Quick Sort

**Difficulty:** Medium

## Problem Statement

Given an integer array `nums` and two indices `left` and `right`, sort the elements within the specified range `[left, right]` in **ascending order** using the Quick Sort algorithm.

Quick Sort follows the **divide and conquer** approach:

1. Select a pivot element (the implementation uses the last element as the pivot).
2. Partition the array so that elements smaller than the pivot are placed before it, while elements greater than or equal to the pivot are placed after it.
3. Recursively sort the portions on either side of the pivot.

The sorting must modify the original array rather than return a new sorted array.

## Expected Time Complexity

- **Average Time:** \(O(n \log n)\), where \(n\) is the number of elements in the specified range.
- **Worst-case Time:** \(O(n^2)\), which can occur when the pivot repeatedly produces highly unbalanced partitions.
- **Space:** \(O(\log n)\) average auxiliary space for the recursion stack, and \(O(n)\) in the worst case.

## Function Signatures

```java
public static void quickSort(int[] nums, int left, int right)

public static int partition(int[] nums, int left, int right)
```

## Parameters

- `nums`: The integer array to sort.
- `left`: The starting index of the range to sort, inclusive.
- `right`: The ending index of the range to sort, inclusive.

The `partition` helper method also uses these parameters to determine the portion of the array being partitioned.

## Return Value

- `quickSort` returns `void` and sorts the specified range of the original array in place.
- `partition` returns the final index of the pivot after partitioning.

## Examples

### Example 1

**Input**
```text
nums = [4, 7, 2, 8, 1, 3, 6, 9, 5]
left = 0
right = 8
```

**Output**
```text
[1, 2, 3, 4, 5, 6, 7, 8, 9]
```

**Explanation:** Quick Sort repeatedly partitions the array around selected pivots and recursively sorts the resulting partitions.

### Example 2

**Input**
```text
nums = [10, 5, 3, 8, 2, 6]
left = 0
right = 5
```

**Output**
```text
[2, 3, 5, 6, 8, 10]
```

**Explanation:** The entire array is rearranged into ascending order using the Quick Sort algorithm.

### Example 3

**Input**
```text
nums = [0, 0, 0, 0]
left = 0
right = 3
```

**Output**
```text
[0, 0, 0, 0]
```

**Explanation:** All elements are equal, so the array remains unchanged after sorting.

### Example 4

**Input**
```text
nums = [10, 5, 3, 8, 2, 6]
left = 1
right = 4
```

**Output**
```text
[10, 2, 3, 5, 8, 6]
```

**Explanation:** Only the elements between indices `1` and `4` are sorted. Elements outside the specified range remain unchanged.

## Constraints

- `nums` contains valid Java `int` values.
- \(0 \leq left \leq right < \text{nums.length}\) for a non-empty range.
- The range `[left, right]` is inclusive.
- Duplicate elements are allowed.
- Elements outside the specified range must remain unchanged.

## Implementation Note

The implementation uses the **Lomuto partition scheme**, selecting the last element as the pivot and placing strictly smaller elements before it.

For arrays containing many duplicate elements or arrays that are already sorted, this pivot strategy can produce highly unbalanced partitions, resulting in \(O(n^2)\) time complexity and potentially \(O(n)\) recursion depth. A randomized pivot or three-way partitioning strategy can improve performance in such cases.




