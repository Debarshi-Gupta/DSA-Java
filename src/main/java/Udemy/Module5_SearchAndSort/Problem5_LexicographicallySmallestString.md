# Lexicographically Smallest String

**Difficulty:** Medium

## Problem Statement

Given an array of strings `str`, rearrange its elements so that concatenating them in the resulting order produces the **lexicographically smallest possible string**.

To determine the optimal ordering of two strings `a` and `b`, compare the concatenations `a + b` and `b + a`.

- If `a + b` is lexicographically smaller, place `a` before `b`.
- Otherwise, place `b` before `a`.

Sort the original array in place using this custom comparison strategy.

## Expected Time Complexity

- **Time:** \(O(n \log n \cdot L)\), where \(n\) is the number of strings and \(L\) is the maximum combined length of two strings being compared.
- **Space:** \(O(n)\) auxiliary space for sorting, excluding temporary strings created during comparisons.

## Function Signature

```java
public static void lexicographicallySmallestString(String[] str)
```

## Parameters

- `str`: An array of strings to rearrange.

## Return Value

The method returns `void`. Instead, it modifies the original array in place so that concatenating its elements produces the lexicographically smallest possible string.

## Examples

### Example 1

**Input**
```text
str = ["a", "ab", "aba"]
```

**Output**
```text
["a", "aba", "ab"]
```

**Explanation:** The optimal ordering is `["a", "aba", "ab"]`.

Concatenating the strings produces:

```text
"a" + "aba" + "ab" = "aabaab"
```

This is lexicographically smaller than alternative arrangements such as `"aababa"`.

### Example 2

**Input**
```text
str = ["b", "ba"]
```

**Output**
```text
["ba", "b"]
```

**Explanation:** Comparing `"bba"` with `"bab"` shows that `"bab"` is lexicographically smaller. Therefore, `"ba"` must appear before `"b"`.

### Example 3

**Input**
```text
str = ["c", "a", "b"]
```

**Output**
```text
["a", "b", "c"]
```

**Explanation:** Concatenating the strings in ascending lexicographical order produces `"abc"`, which is the smallest possible arrangement.

### Example 4

**Input**
```text
str = ["ab", "ab", "a"]
```

**Output**
```text
["a", "ab", "ab"]
```

**Explanation:** The optimal concatenation is `"aabab"`. Duplicate strings are allowed.

## Constraints

- `str` contains non-null strings.
- The array may contain duplicate strings.
- The original strings must not be modified.
- All elements must be included exactly once in the resulting arrangement.
- The comparison follows Java's lexicographical string ordering.