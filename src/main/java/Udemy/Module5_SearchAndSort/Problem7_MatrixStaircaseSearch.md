# Matrix Staircase Search

**Difficulty:** Medium

## Problem Statement

Given a non-empty rectangular matrix of integers sorted in ascending order both row-wise and column-wise, and an integer `target`, find the position of the target element in the matrix.

Return an integer array containing two elements:

- The first element represents the row index.
- The second element represents the column index.

If the target is not present in the matrix, return `[-1, -1]`.

The matrix follows these sorting properties:

- Each row is sorted in ascending order from left to right.
- Each column is sorted in ascending order from top to bottom.

Use the staircase search approach by starting from the top-right corner of the matrix:

- If the current element equals the target, return its position.
- If the current element is smaller than the target, move down to the next row.
- If the current element is greater than the target, move left to the previous column.

Continue until the target is found or the search space is exhausted.

If duplicate values exist, returning any valid occurrence of the target is acceptable.

## Expected Time Complexity

- **Time:** O(m + n), where `m` is the number of rows and `n` is the number of columns. In each iteration, either the row index increases or the column index decreases, resulting in at most `m + n - 1` iterations.
- **Space:** O(1) auxiliary space, as the algorithm uses only a constant number of variables. The returned two-element array requires constant output space.

## Function Signature(s)

```java
public static int[] matrixStaircaseSearch(int[][] matrix, int target)
```

## Parameters

- `matrix`: A non-empty rectangular 2D integer array sorted in ascending order both row-wise and column-wise.
- `target`: The integer value to search for in the matrix.

## Return Value

Returns an integer array of size 2 containing the coordinates of the target:

- `result[0]`: Row index of the target.
- `result[1]`: Column index of the target.

If the target is not found, returns `[-1, -1]`.

The original matrix is not modified.

## Examples

### Example 1

**Input**
```text
matrix = [
    [1, 4, 9],
    [2, 5, 10],
    [6, 7, 11]
]
target = 10
```

**Output**
```text
[1, 2]
```

**Explanation:**

Start searching from the top-right corner at index `(0, 2)`, where the value is `9`.

1. `9 < 10`, so move down to `(1, 2)`.
2. The value at `(1, 2)` is `10`, which matches the target.

Therefore, return `[1, 2]`.

### Example 2

**Input**
```text
matrix = [
    [1, 4, 9],
    [2, 5, 10],
    [6, 7, 11]
]
target = 8
```

**Output**
```text
[-1, -1]
```

**Explanation:**

Start at `(0, 2)` with value `9`.

1. `9 > 8`, so move left to `(0, 1)`, where the value is `4`.
2. `4 < 8`, so move down to `(1, 1)`, where the value is `5`.
3. `5 < 8`, so move down to `(2, 1)`, where the value is `7`.
4. `7 < 8`, so move down, exhausting the available rows.

The target does not exist in the matrix, so return `[-1, -1]`.

### Example 3

**Input**
```text
matrix = [
    [1, 4, 9],
    [2, 5, 10],
    [6, 7, 11]
]
target = 0
```

**Output**
```text
[-1, -1]
```

**Explanation:**

The top-right element is `9`, which is greater than the target.

Moving left through the first row gives `4` and then `1`, both greater than `0`.

Moving beyond the first column exhausts the search space. Therefore, return `[-1, -1]`.

### Example 4

**Input**
```text
matrix = [
    [1, 4, 9],
    [2, 5, 10],
    [6, 7, 11]
]
target = 1
```

**Output**
```text
[0, 0]
```

**Explanation:**

Start at `(0, 2)` with value `9`.

1. `9 > 1`, so move left to `(0, 1)`, where the value is `4`.
2. `4 > 1`, so move left to `(0, 0)`.
3. The value at `(0, 0)` is `1`, which matches the target.

Therefore, return `[0, 0]`.

## Constraints

- `1 <= matrix.length <= 10^4`.
- `1 <= matrix[i].length <= 10^4`.
- The matrix must be rectangular, meaning every row has the same number of columns.
- Each row is sorted in non-decreasing order from left to right.
- Each column is sorted in non-decreasing order from top to bottom.
- `-10^9 <= matrix[i][j] <= 10^9`.
- `-10^9 <= target <= 10^9`.
- Duplicate values are allowed.
- The matrix is guaranteed to be non-null and non-empty.
- Matrix elements and the target are Java `int` values, so no arithmetic aggregation or integer overflow is involved.