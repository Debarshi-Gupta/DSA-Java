# Merge Sort

**Difficulty:** Medium

## Problem Statement

Given an integer array `nums` and two indices `left` and `right`, sort the elements within the specified range `[left, right]` in **ascending order** using the Merge Sort algorithm.

Merge Sort follows the **divide and conquer** approach:

1. Divide the array into two halves.
2. Recursively sort each half.
3. Merge the two sorted halves into a single sorted section.

The sorting must modify the original array rather than return a new sorted array.

## Expected Time Complexity

- **Time:** \(O(n \log n)\), where \(n\) is the number of elements in the range being sorted.
- **Space:** \(O(n)\) auxiliary space for the temporary arrays used during merging, plus \(O(\log n)\) recursion stack space.

## Function Signatures

```java
public static void mergeSort(int[] nums, int left, int right)

public static void merge(int[] nums, int left, int mid, int right)
```

## Parameters

- `nums`: The integer array to sort.
- `left`: The starting index of the range to sort, inclusive.
- `right`: The ending index of the range to sort, inclusive.
- `mid`: The midpoint separating the two sorted halves; used by the `merge` helper method.

## Return Value

Both methods return `void`. The original array is modified directly, with the specified range sorted in ascending order.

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

**Explanation:** The entire array is divided into smaller subarrays, recursively sorted, and merged to produce the final sorted array.

### Example 2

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

### Example 3

**Input**
```text
nums = [5, 4, 3, 2, 1]
left = 0
right = 4
```

**Output**
```text
[1, 2, 3, 4, 5]
```

**Explanation:** The array is initially sorted in descending order. Merge Sort rearranges its elements into ascending order.

### Example 4

**Input**
```text
nums = [1, 2, 3, 4, 5]
left = 0
right = 4
```

**Output**
```text
[1, 2, 3, 4, 5]
```

**Explanation:** The array is already sorted, so its contents remain unchanged.

## Constraints

- \(1 \leq \text{nums.length} \leq 10^5\)
- \(-10^9 \leq \text{nums}[i] \leq 10^9\)
- \(0 \leq left \leq right < \text{nums.length}\)
- The range `[left, right]` is inclusive.
- Elements outside the specified range must remain unchanged.
- Duplicate elements are allowed.