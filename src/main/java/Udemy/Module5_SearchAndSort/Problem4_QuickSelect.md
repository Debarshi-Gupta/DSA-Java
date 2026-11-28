# Quick Select

**Difficulty:** Medium

## Problem Statement

Given an integer array `nums` and an integer `k`, find the **k-th smallest element** in the array using the Quick Select algorithm.

Quick Select is based on the partitioning technique used in Quick Sort, but instead of recursively sorting both partitions, it only explores the partition containing the desired element.

The algorithm works as follows:

1. Select a pivot element (the implementation uses the last element as the pivot).
2. Partition the array so that elements smaller than the pivot appear before it.
3. Determine the pivot's final sorted position.
4. If the pivot is at position `k - 1`, return it.
5. Otherwise, recursively search only the relevant partition.

**Note:** `k` is 1-indexed. The implementation assumes the initial search range starts at index `0` and covers the entire array.

## Expected Time Complexity

- **Average Time:** \(O(n)\), where \(n\) is the length of the array.
- **Worst-case Time:** \(O(n^2)\), which can occur when the pivot repeatedly produces highly unbalanced partitions.
- **Space:** \(O(\log n)\) average auxiliary space for the recursion stack, and \(O(n)\) in the worst case.

## Function Signatures

```java
public static int quickSelect(int[] nums, int left, int right, int k)

public static int partition(int[] nums, int left, int right)
```

## Parameters

- `nums`: The integer array in which the k-th smallest element must be found.
- `left`: The starting index of the current search range, inclusive.
- `right`: The ending index of the current search range, inclusive.
- `k`: The 1-based rank of the desired smallest element.

## Return Value

The k-th smallest element in the array.

The original array may be rearranged during partitioning and is not guaranteed to be fully sorted after the operation.

## Examples

### Example 1

**Input**
```text
nums = [3, 5, 2, 1, 4]
k = 2
```

**Output**
```text
2
```

**Explanation:** Sorting the array would produce `[1, 2, 3, 4, 5]`. The second smallest element is `2`.

### Example 2

**Input**
```text
nums = [7, 10, 4, 3, 20, 15]
k = 3
```

**Output**
```text
7
```

**Explanation:** The sorted array is `[3, 4, 7, 10, 15, 20]`. The third smallest element is `7`.

### Example 3

**Input**
```text
nums = [5, 5, 2, 1, 5]
k = 4
```

**Output**
```text
5
```

**Explanation:** The sorted array is `[1, 2, 5, 5, 5]`. The fourth smallest element is `5`.

### Example 4

**Input**
```text
nums = [9]
k = 1
```

**Output**
```text
9
```

**Explanation:** Since the array contains only one element, that element is also the smallest.

### Example 5

**Input**
```text
nums = [8, 3, 6, 2, 9, 1]
k = 1
```

**Output**
```text
1
```

**Explanation:** The first smallest element is the minimum element in the array.

## Constraints

- \(1 \leq \text{nums.length} \leq 10^5\)
- `nums[i]` can be any valid Java `int`.
- \(1 \leq k \leq \text{nums.length}\)
- The initial search range must be `[0, nums.length - 1]`.
- `k` is 1-indexed.
- Duplicate elements are allowed.

## Implementation Note

The implementation uses the **Lomuto partition scheme**, selecting the last element as the pivot.

Unlike Quick Sort, Quick Select recursively processes only one partition, which gives it an average time complexity of \(O(n)\).

For arrays containing many duplicate elements or arrays that are already sorted, the last-element pivot strategy can result in \(O(n^2)\) worst-case time complexity.