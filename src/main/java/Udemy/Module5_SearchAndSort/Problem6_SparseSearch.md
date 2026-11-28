# Sparse Search

**Difficulty:** Medium

## Problem Statement

Given a sorted array of strings `str` containing empty strings (`""`) interspersed between non-empty strings, and a target string `target`, find the position of the target in the array.

The non-empty strings are sorted in lexicographical order, while empty strings may appear at any position.

Use a modified **Binary Search** algorithm:

1. Calculate the middle index of the current search range.
2. If the middle element is non-empty, compare it with the target and adjust the search range accordingly.
3. If the middle element is empty, search outward from the middle to find a non-empty element.
4. Use the identified non-empty element to continue the binary search.

Return the **1-based position** of the target if it exists; otherwise, return `-1`.

## Expected Time Complexity

- **Average Time:** \(O(\log n)\) when non-empty elements are encountered near the middle positions.
- **Worst-case Time:** \(O(n)\) when many empty strings require extensive scanning.
- **Space:** \(O(1)\) auxiliary space.

## Function Signature

```java
public static int sparseSearch(String[] str, String target)
```

## Parameters

- `str`: A lexicographically sorted array of non-empty strings with empty strings interspersed between them.
- `target`: The non-empty string to search for.

## Return Value

- The **1-based position** of `target` in the array if it exists.
- `-1` if the target is not found.

## Examples

### Example 1

**Input**
```text
str = ["ai", "", "", "bat", "", "", "car", "cat", "", "", "dog", ""]
target = "bat"
```

**Output**
```text
4
```

**Explanation:** The target `"bat"` is located at index `3` (zero-based), so the method returns position `4`.

### Example 2

**Input**
```text
str = ["ai", "", "", "bat", "", "", "car", "cat", "", "", "dog", ""]
target = "bar"
```

**Output**
```text
-1
```

**Explanation:** The non-empty strings are sorted lexicographically, but `"bar"` does not exist in the array.

### Example 3

**Input**
```text
str = ["at", "", "", "ball", "", "car", "", "dog"]
target = "dog"
```

**Output**
```text
8
```

**Explanation:** The target `"dog"` is located at index `7` (zero-based), so the method returns position `8`.

### Example 4

**Input**
```text
str = ["a", "", "", "b", "", "c"]
target = "a"
```

**Output**
```text
1
```

**Explanation:** The target is located at the first position of the array.

### Example 5

**Input**
```text
str = ["", "", ""]
target = "hello"
```

**Output**
```text
-1
```

**Explanation:** The array contains no non-empty strings, so the target cannot be found.

## Constraints

- \(0 \leq \text{str.length} \leq 10^5\)
- `str` contains non-null strings.
- All non-empty strings are sorted in lexicographical order.
- Empty strings may appear at any position, including the beginning and end.
- `target` is a non-empty string.
- Duplicate non-empty strings are allowed.
- The returned position is 1-based.