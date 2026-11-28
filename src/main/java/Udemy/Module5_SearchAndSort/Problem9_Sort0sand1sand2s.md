# Sort 0s, 1s, and 2s

**Difficulty:** Medium

## Problem Statement

Given an integer array `nums` containing only the values `0`, `1`, and `2`, sort the array in ascending order.

The sorting must be performed **in-place**, without using an additional array or any other data structure proportional to the input size.

The final array must have all occurrences of `0` first, followed by all occurrences of `1`, and finally all occurrences of `2`.

Use a three-way partitioning approach (Dutch National Flag algorithm) to sort the array in a single traversal.

The relative order of equal elements or elements with different values does not need to be preserved.

## Expected Time Complexity

- **Time:** O(n), where `n` is the length of the array. Each element is examined a constant number of times, resulting in a single-pass linear-time algorithm.
- **Space:** O(1) auxiliary space. The sorting is performed in-place using only a constant number of additional variables.

## Function Signature(s)

```java
public static void sort0sAnd1sAnd2s(int[] nums)
```

## Parameters

- `nums`: An integer array containing only `0`, `1`, and `2`, which must be sorted in ascending order.

## Return Value

The method does not return anything (`void`).

It modifies the original input array in-place so that all `0`s appear before `1`s, and all `1`s appear before `2`s.

No additional array is created to store the sorted result.

## Examples

### Example 1

**Input**
```text
nums = [0, 0, 1, 2, 0, 1, 2, 0]
```

**Output**
```text
[0, 0, 0, 0, 1, 1, 2, 2]
```

**Explanation:**

The array contains:
- Four occurrences of `0`.
- Two occurrences of `1`.
- Two occurrences of `2`.

After sorting in ascending order, all zeros appear first, followed by ones and then twos.

The original array is modified to `[0, 0, 0, 0, 1, 1, 2, 2]`.

### Example 2

**Input**
```text
nums = [2, 2, 2, 0, 0, 0]
```

**Output**
```text
[0, 0, 0, 2, 2, 2]
```

**Explanation:**

The array contains only zeros and twos, with no occurrences of `1`.

After sorting, all zeros appear before all twos.

### Example 3

**Input**
```text
nums = [2, 0, 2, 1, 1, 0]
```

**Output**
```text
[0, 0, 1, 1, 2, 2]
```

**Explanation:**

The array contains:
- Two occurrences of `0`.
- Two occurrences of `1`.
- Two occurrences of `2`.

After rearranging the elements in ascending order, the resulting array is `[0, 0, 1, 1, 2, 2]`.

### Example 4

**Input**
```text
nums = [1, 1, 1, 1]
```

**Output**
```text
[1, 1, 1, 1]
```

**Explanation:**

All elements are already equal to `1`.

The array is already sorted, so no rearrangement is necessary.

## Constraints

- `0 <= nums.length`.
- `nums` is a non-null integer array.
- Every element in `nums` is guaranteed to be either `0`, `1`, or `2`.
- The array must be sorted in-place.
- The relative order of elements does not need to be preserved.
- The algorithm should run in O(n) time and use O(1) auxiliary space.