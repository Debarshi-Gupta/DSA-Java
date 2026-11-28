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